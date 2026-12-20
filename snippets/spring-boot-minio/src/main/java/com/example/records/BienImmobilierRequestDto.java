package com.example.records;

import com.example.enums.TypeBien;
import jakarta.validation.constraints.*;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;

public record BienImmobilierRequestDto(

        @NotBlank
        String reference,

        @NotBlank
        String titre,

        @Size(max = 2000)
        String description,

        @NotNull
        TypeBien typeBien,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal prix,

        @NotNull
        @Positive
        Double superficie,

        @PositiveOrZero
        Integer nombreChambres,

        @PositiveOrZero
        Integer nombreSallesBain,

        String ville,

        String adresse

) {
}