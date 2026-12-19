package com.example.jobs.processors;

import com.example.entities.BankTransfer;
import com.example.enums.TransferStatus;
import com.example.mappers.BankTransferMapper;
import com.example.records.BankTransferValidationDto;
import com.example.services.BankTransferService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;
import java.util.Set;

@Slf4j
@Component
@RequiredArgsConstructor
public class BankTransferProcessor implements ItemProcessor<BankTransfer, BankTransfer> {

    private final Validator validator;
    private final BankTransferService bankTransferService;
    private final BankTransferMapper bankTransferMapper;

    @Override
    public BankTransfer process(BankTransfer transfer) {

        BankTransferValidationDto dto = bankTransferMapper.toDto(transfer);

        Set<ConstraintViolation<BankTransferValidationDto>> violations =
                validator.validate(dto);

        if (!violations.isEmpty()) {
            log.warn("Validation failed for transfer ID {}: {}",
                    transfer.getId(), violations);

            transfer.setStatus(TransferStatus.REJECTED);
            return transfer;
        }

        if (!bankTransferService.isValid(transfer)) {
            log.warn("Business validation failed for transfer ID {}",
                    transfer.getId());

            transfer.setStatus(TransferStatus.REJECTED);
            return transfer;
        }

        try {
            bankTransferService.executeTransfer(transfer);
            transfer.setStatus(TransferStatus.PROCESSED);

        } catch (Exception ex) {
            log.error("Transfer execution failed for ID {}",
                    transfer.getId(), ex);

            throw ex;
        }

        return transfer;
    }
}
