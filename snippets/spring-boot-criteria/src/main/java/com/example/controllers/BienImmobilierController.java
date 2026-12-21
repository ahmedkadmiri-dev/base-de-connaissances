
package com.example.controllers;

import com.example.records.BienImmobilierResponseDto;
import com.example.records.BienImmobilierSearchCriteria;
import com.example.services.impl.BienImmobilierServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/biens")
@RequiredArgsConstructor
public class BienImmobilierController {

    private final BienImmobilierServiceImpl service;

    @GetMapping("/recherche")
    public Page<BienImmobilierResponseDto> rechercher(
            @ModelAttribute BienImmobilierSearchCriteria criteria,
            Pageable pageable) {

        return service.rechercher(criteria, pageable);
    }
}
