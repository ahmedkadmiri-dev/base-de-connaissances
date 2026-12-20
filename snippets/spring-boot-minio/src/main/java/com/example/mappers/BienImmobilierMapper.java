package com.example.mappers;

import com.example.entities.BienImmobilier;
import com.example.records.BienImmobilierRequestDto;
import com.example.records.BienImmobilierResponseDto;
import org.mapstruct.Mapper;

@Mapper(
        componentModel = "spring",
        uses = BienImageMapper.class
)
public interface BienImmobilierMapper {

    // Request DTO -> Entity
    BienImmobilier toEntity(BienImmobilierRequestDto dto);

    // Entity -> Response DTO
    BienImmobilierResponseDto toDto(BienImmobilier entity);
}