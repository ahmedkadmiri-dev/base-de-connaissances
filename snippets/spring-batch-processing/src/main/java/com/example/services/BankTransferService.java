package com.example.services;

import com.example.entities.BankTransfer;

public interface BankTransferService {

    boolean isValid(BankTransfer transfer);
    void executeTransfer(BankTransfer transfer);
}
