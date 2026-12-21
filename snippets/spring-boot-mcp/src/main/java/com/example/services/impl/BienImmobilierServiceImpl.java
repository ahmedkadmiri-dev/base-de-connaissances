package com.example.services.impl;

import com.example.entities.BienImmobilier;
import com.example.enums.TypeBien;
import com.example.mappers.BienImmobilierMapper;
import com.example.records.BienImmobilierRequestDto;
import com.example.records.BienImmobilierResponseDto;
import com.example.repositories.BienImmobilierRepository;
import com.example.services.BienImmobilierService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BienImmobilierServiceImpl implements BienImmobilierService {

    private final BienImmobilierRepository bienRepository;
    private final BienImmobilierMapper bienImmobilierMapper;

    public List<BienImmobilierResponseDto> findAll() {
        return bienRepository.findAll()
                .stream()
                .map(bienImmobilierMapper::toDto)
                .toList();
    }

    public BienImmobilierResponseDto findById(Long id) {
        BienImmobilier bien = bienRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Bien immobilier introuvable : " + id
                ));

        return bienImmobilierMapper.toDto(bien);
    }

    public List<BienImmobilierResponseDto> findByVille(String ville) {
        return bienRepository.findByVilleContainingIgnoreCase(ville)
                .stream()
                .map(bienImmobilierMapper::toDto)
                .toList();
    }

    public List<BienImmobilierResponseDto> findByType(TypeBien typeBien) {
        return bienRepository.findByTypeBien(typeBien)
                .stream()
                .map(bienImmobilierMapper::toDto)
                .toList();
    }

    public List<BienImmobilierResponseDto> findByPrixBetween(
            BigDecimal prixMin,
            BigDecimal prixMax
    ) {
        if (prixMin.compareTo(prixMax) > 0) {
            throw new IllegalArgumentException(
                    "Le prix minimum doit être inférieur au prix maximum"
            );
        }

        return bienRepository.findByPrixBetween(prixMin, prixMax)
                .stream()
                .map(bienImmobilierMapper::toDto)
                .toList();
    }

    public List<BienImmobilierResponseDto> findByVilleAndType(
            String ville,
            TypeBien typeBien
    ) {
        return bienRepository.findByVilleContainingIgnoreCaseAndTypeBien(ville, typeBien)
                .stream()
                .map(bienImmobilierMapper::toDto)
                .toList();
    }

    @Transactional
    public BienImmobilierResponseDto create(BienImmobilierRequestDto request) {
        BienImmobilier bien = bienImmobilierMapper.toEntity(request);
        BienImmobilier savedBien = bienRepository.save(bien);

        return bienImmobilierMapper.toDto(savedBien);
    }
}