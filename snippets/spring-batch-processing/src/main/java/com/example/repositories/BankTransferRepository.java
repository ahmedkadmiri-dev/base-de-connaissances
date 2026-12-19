package com.example.repositories;

import com.example.entities.BankTransfer;
import com.example.enums.TransferStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankTransferRepository extends JpaRepository<BankTransfer, Long> {

    Page<BankTransfer> findByStatus(TransferStatus status, Pageable pageable);
}
