package com.example.controllers;

import com.example.entities.BienImmobilier;
import com.example.records.BienImmobilierRequestDto;
import com.example.records.BienImmobilierResponseDto;
import com.example.services.BienImmobilierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/biens")
@RequiredArgsConstructor
public class BienImmobilierController {

    private final BienImmobilierService bienImmobilierService;

    @GetMapping
    public Page<BienImmobilierResponseDto> getBiens(
            @PageableDefault(
                    page = 0,
                    size = 10,
                    sort = "dateCreation",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        return bienImmobilierService.getBiens(pageable);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<BienImmobilierResponseDto> createBien(
            @Valid @RequestPart("bien") BienImmobilierRequestDto bien,
            @RequestPart(value = "images", required = false) List<MultipartFile> images) {

        return ResponseEntity.status(HttpStatus.CREATED).body(
                bienImmobilierService.createBien(bien, images));
    }
}
