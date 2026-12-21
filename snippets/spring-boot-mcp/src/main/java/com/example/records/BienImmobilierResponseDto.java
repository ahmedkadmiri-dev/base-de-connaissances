package com.example.records;

import com.example.enums.TypeBien;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BienImmobilierResponseDto(
        Long id,
        String reference,
        String titre,
        String description,
        TypeBien typeBien,
        BigDecimal prix,
        Double superficie,
        Integer nombreChambres,
        Integer nombreSallesBain,
        String ville,
        String adresse,
        LocalDateTime dateCreation
) {
}