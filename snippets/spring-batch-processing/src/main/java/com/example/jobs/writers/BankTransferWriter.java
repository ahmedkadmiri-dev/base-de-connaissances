
package com.example.jobs.writers;

import com.example.entities.BankTransfer;
import com.example.repositories.BankTransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BankTransferWriter implements ItemWriter<BankTransfer> {

    private final BankTransferRepository repository;

    @Override
    public void write(Chunk<? extends BankTransfer> chunk) {
        repository.saveAll(chunk.getItems());
    }
}
