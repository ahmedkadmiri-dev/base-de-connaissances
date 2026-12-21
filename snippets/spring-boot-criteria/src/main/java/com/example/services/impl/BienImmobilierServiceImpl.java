
package com.example.services.impl;

import com.example.entities.BienImmobilier;
import com.example.mappers.BienImmobilierMapper;
import com.example.records.BienImmobilierResponseDto;
import com.example.records.BienImmobilierSearchCriteria;
import com.example.repositories.BienImmobilierRepository;
import com.example.services.BienImmobilierService;
import com.example.specifications.BienImmobilierSpecification;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BienImmobilierServiceImpl implements BienImmobilierService {

    private final BienImmobilierRepository repository;

    private final BienImmobilierMapper mapper;

    public Page<BienImmobilierResponseDto> rechercher(
            BienImmobilierSearchCriteria criteria,
            Pageable pageable) {

        Specification<BienImmobilier> specification =
            BienImmobilierSpecification.rechercher(criteria);

        return repository.findAll(specification, pageable)
                .map(mapper::toDto);
    }
}
