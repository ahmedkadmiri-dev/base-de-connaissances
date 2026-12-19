package com.example.jobs.config;

import com.example.entities.BankTransfer;
import com.example.jobs.processors.BankTransferProcessor;
import com.example.jobs.writers.BankTransferWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.data.RepositoryItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@RequiredArgsConstructor
public class BankTransferJobConfig {

    private static final int CHUNK_SIZE = 10;

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;
    private final RepositoryItemReader<BankTransfer> bankTransferReader;
    private final BankTransferProcessor bankTransferProcessor;
    private final BankTransferWriter bankTransferWriter;

    @Bean
    public Job bankTransferJob() {
        return new JobBuilder("bankTransferJob", jobRepository)
                .start(bankTransferStep())
                .build();
    }

    @Bean
    public Step bankTransferStep() {
        return new StepBuilder("bankTransferStep", jobRepository)
                .<BankTransfer, BankTransfer>chunk(CHUNK_SIZE)
                .transactionManager(transactionManager)
                .reader(bankTransferReader)
                .processor(bankTransferProcessor)
                .writer(bankTransferWriter)
                .build();
    }
}