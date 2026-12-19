package com.example.services.impl;

import com.example.entities.BankTransfer;
import com.example.enums.TransferStatus;
import com.example.repositories.BankTransferRepository;
import com.example.services.BankTransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class BankTransferServiceImpl implements BankTransferService {

    private final BankTransferRepository repository;

    @Override
    public boolean isValid(BankTransfer transfer) {
        return !transfer.getSourceAccount()
                .equals(transfer.getDestinationAccount());
    }

    @Override
    public void executeTransfer(BankTransfer transfer) {

        // 1. Débiter le compte source
        debit(transfer.getSourceAccount(), transfer.getAmount());

        // 2. Créditer le compte destinataire
        credit(transfer.getDestinationAccount(), transfer.getAmount());

        // 3. Marquer le transfert comme traité
        transfer.setStatus(TransferStatus.PROCESSED);

        repository.save(transfer);
    }

    private void debit(String account, java.math.BigDecimal amount) {
        // TODO : logique de débit
    }

    private void credit(String account, java.math.BigDecimal amount) {
        // TODO : logique de crédit
    }
}
