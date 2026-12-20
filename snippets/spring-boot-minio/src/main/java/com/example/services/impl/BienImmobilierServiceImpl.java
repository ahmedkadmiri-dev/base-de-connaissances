package com.example.services.impl;

import com.example.entities.BienImage;
import com.example.entities.BienImmobilier;
import com.example.exception.ApiException;
import com.example.mappers.BienImmobilierMapper;
import com.example.records.BienImageResponseDto;
import com.example.records.BienImmobilierRequestDto;
import com.example.records.BienImmobilierResponseDto;
import com.example.repositories.BienImmobilierRepository;
import com.example.services.BienImmobilierService;
import com.example.services.MinioService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BienImmobilierServiceImpl implements BienImmobilierService {

    private final BienImmobilierRepository bienImmobilierRepository;
    private final MinioService minioService;
    private final BienImmobilierMapper bienImmobilierMapper;

    @Override
    public Page<BienImmobilierResponseDto> getBiens(Pageable pageable) {

        return bienImmobilierRepository.findAll(pageable)
                .map(bien -> {
                    BienImmobilierResponseDto dto = bienImmobilierMapper.toDto(bien);

                    List<BienImageResponseDto> imagesDto = dto.images().stream()
                            .map(this::generateImageUrls)
                            .toList();

                    return new BienImmobilierResponseDto(
                            dto.id(),
                            dto.reference(),
                            dto.titre(),
                            dto.description(),
                            dto.typeBien(),
                            dto.prix(),
                            dto.superficie(),
                            dto.nombreChambres(),
                            dto.nombreSallesBain(),
                            dto.ville(),
                            dto.adresse(),
                            dto.dateCreation(),
                            imagesDto
                    );
                });
    }

    @Override
    @Transactional
    public BienImmobilierResponseDto createBien(
            BienImmobilierRequestDto request,
            List<MultipartFile> images) {

        BienImmobilier bien = bienImmobilierMapper.toEntity(request);
        bien.setDateCreation(LocalDateTime.now());
        bien.setImages(new ArrayList<>());

        // Sauvegarde initiale pour générer l'identifiant
        bien = bienImmobilierRepository.save(bien);

        List<String> uploadedObjects = new ArrayList<>();

        try {
            // Upload des images dans MinIO
            if (images != null) {
                for (MultipartFile file : images) {

                    if (file == null || file.isEmpty()) {
                        continue;
                    }

                    String fileName = StringUtils.cleanPath(
                            file.getOriginalFilename() != null
                                    ? file.getOriginalFilename()
                                    : "image"
                    );

                    String extension = StringUtils.getFilenameExtension(fileName);

                    String objectName = "biens/" + bien.getId() + "/"
                            + UUID.randomUUID()
                            + (extension != null ? "." + extension : "");

                    try (var inputStream = file.getInputStream()) {
                        minioService.upload(
                                objectName,
                                inputStream,
                                file.getSize(),
                                file.getContentType()
                        );
                    }

                    uploadedObjects.add(objectName);

                    // Création de l'entité BienImage
                    BienImage image = BienImage.builder()
                            .fileName(fileName)
                            .objectName(objectName)
                            .contentType(file.getContentType())
                            .size(file.getSize())
                            .bien(bien)
                            .build();

                    bien.getImages().add(image);
                }
            }

            // Sauvegarde des métadonnées des images
            bien = bienImmobilierRepository.save(bien);

            // Conversion Entity vers Response DTO
            BienImmobilierResponseDto dto = bienImmobilierMapper.toDto(bien);

            // Génération des deux URLs MinIO
            List<BienImageResponseDto> imagesDto = dto.images().stream()
                    .map(this::generateImageUrls)
                    .toList();

            return new BienImmobilierResponseDto(
                    dto.id(),
                    dto.reference(),
                    dto.titre(),
                    dto.description(),
                    dto.typeBien(),
                    dto.prix(),
                    dto.superficie(),
                    dto.nombreChambres(),
                    dto.nombreSallesBain(),
                    dto.ville(),
                    dto.adresse(),
                    dto.dateCreation(),
                    imagesDto
            );

        } catch (Exception exception) {

            // Suppression des fichiers déjà uploadés en cas d'échec
            for (String objectName : uploadedObjects) {
                try {
                    minioService.delete(objectName);
                } catch (Exception cleanupException) {
                    exception.addSuppressed(cleanupException);
                }
            }

            throw new ApiException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "BIEN_UPLOAD_IMAGES_EXCEPTION",
                    new Object[]{bien.getReference()},
                    null
            );
        }
    }

    /**
     * Génère les URLs d'affichage et de téléchargement MinIO.
     */
    private BienImageResponseDto generateImageUrls(BienImageResponseDto image) {

        try {
            String showUrl = minioService.getPresignedUrl(
                    image.objectName(),
                    image.fileName()
            );

            String downloadUrl = minioService.getPresignedDownloadUrl(
                    image.objectName(),
                    image.fileName()
            );

            return new BienImageResponseDto(
                    image.id(),
                    image.fileName(),
                    image.objectName(),
                    image.contentType(),
                    image.size(),
                    showUrl,
                    downloadUrl
            );

        } catch (Exception exception) {
            throw new ApiException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "BIEN_IMAGE_URL_EXCEPTION",
                    new Object[]{image.objectName()},
                    null
            );
        }
    }
}