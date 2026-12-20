package com.example.services;

import com.example.records.BienImmobilierRequestDto;
import com.example.records.BienImmobilierResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface BienImmobilierService {

    Page<BienImmobilierResponseDto> getBiens(Pageable pageable);

    BienImmobilierResponseDto createBien(BienImmobilierRequestDto bien, List<MultipartFile> images);
}
