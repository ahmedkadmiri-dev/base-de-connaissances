package com.example.services;

import com.example.enums.TypeBien;
import com.example.records.BienImmobilierRequestDto;
import com.example.records.BienImmobilierResponseDto;
import java.math.BigDecimal;
import java.util.List;

public interface BienImmobilierService {

    List<BienImmobilierResponseDto> findAll();

    BienImmobilierResponseDto findById(Long id);

    List<BienImmobilierResponseDto> findByVille(String ville);

    List<BienImmobilierResponseDto> findByType(TypeBien typeBien);

    List<BienImmobilierResponseDto> findByPrixBetween(
            BigDecimal prixMin,
            BigDecimal prixMax
    );

    List<BienImmobilierResponseDto> findByVilleAndType(
            String ville,
            TypeBien typeBien
    );

    BienImmobilierResponseDto create(BienImmobilierRequestDto request);
}

