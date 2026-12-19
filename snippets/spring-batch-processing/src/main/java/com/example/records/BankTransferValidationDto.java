package com.example.records;

import com.example.enums.TransferStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BankTransferValidationDto(

        Long id,

        @NotBlank(message = "Source account is required")
        String sourceAccount,

        @NotBlank(message = "Destination account is required")
        String destinationAccount,

        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.0", inclusive = false,
                message = "Amount must be greater than zero")
        BigDecimal amount,

        TransferStatus status,

        LocalDateTime createdAt
) {
}