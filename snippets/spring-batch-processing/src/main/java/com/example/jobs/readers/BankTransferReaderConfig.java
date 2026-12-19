package com.example.jobs.readers;

import com.example.entities.BankTransfer;
import com.example.enums.TransferStatus;
import com.example.repositories.BankTransferRepository;
import org.springframework.batch.infrastructure.item.data.RepositoryItemReader;
import org.springframework.batch.infrastructure.item.data.builder.RepositoryItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;
import java.util.List;
import java.util.Map;

@Configuration
public class BankTransferReaderConfig {

    private static final int PAGE_SIZE = 10;

    @Bean
    public RepositoryItemReader<BankTransfer> bankTransferReader(
            BankTransferRepository repository) {

        return new RepositoryItemReaderBuilder<BankTransfer>()
                .name("bankTransferReader")
                .repository(repository)
                .methodName("findByStatus")
                .arguments(List.of(TransferStatus.PENDING))
                .pageSize(PAGE_SIZE)
                .sorts(Map.of("id", Sort.Direction.ASC))
                .saveState(true)
                .build();
    }
}
