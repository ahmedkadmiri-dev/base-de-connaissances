package com.example.mappers;

import com.example.entities.BankTransfer;
import com.example.records.BankTransferValidationDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BankTransferMapper {

    BankTransferValidationDto toDto(BankTransfer transfer);
}