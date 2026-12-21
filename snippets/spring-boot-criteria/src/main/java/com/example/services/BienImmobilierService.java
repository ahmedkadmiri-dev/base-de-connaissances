package com.example.services;

import com.example.entities.BienImmobilier;
import com.example.records.BienImmobilierResponseDto;
import com.example.records.BienImmobilierSearchCriteria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BienImmobilierService {

     Page<BienImmobilierResponseDto> rechercher(
            BienImmobilierSearchCriteria criteria,
            Pageable pageable);
}
