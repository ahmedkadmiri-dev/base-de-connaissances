package com.example.jobs.runners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class BankTransferJobRunner implements ApplicationRunner {

    private final JobOperator jobOperator;
    private final Job bankTransferJob;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        long startTime = System.nanoTime();

        log.info("========== BANK TRANSFER JOB STARTED ==========");

        try {
            JobParameters parameters = new JobParametersBuilder()
                    .addLocalDateTime("executionDate", LocalDateTime.now())
                    .toJobParameters();

            JobExecution execution = jobOperator.start(bankTransferJob, parameters);

            log.info("Job execution ID: {}", execution.getId());
            log.info("Job status: {}", execution.getStatus());

            if (execution.getStatus().isUnsuccessful()) {
                log.error("Bank transfer job failed. Status: {}",
                        execution.getStatus());
            } else {
                log.info("Bank transfer job completed. Status: {}",
                        execution.getStatus());
            }

        } catch (Exception exception) {
            log.error("Error while executing Bank Transfer Job", exception);
            throw exception;

        } finally {
            long duration = System.nanoTime() - startTime;
            long durationMs = duration / 1_000_000;

            log.info("Bank Transfer Job execution duration: {} ms ({} seconds)",
                    durationMs, durationMs / 1000.0);

            log.info("========== BANK TRANSFER JOB FINISHED ==========");
        }
    }
}
