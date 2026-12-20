package com.example.mappers;

import com.example.entities.BienImage;
import com.example.records.BienImageResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BienImageMapper {

    BienImageResponseDto toDto(BienImage entity);
}