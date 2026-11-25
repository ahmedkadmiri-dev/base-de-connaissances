package com.example.config;

import com.example.properties.SegregationProperties;
import com.example.repositories.SegregationRepository;
import com.example.services.SegregationService;
import com.example.services.impl.SegregationServiceImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

@AutoConfiguration
@EnableConfigurationProperties({SegregationProperties.class})
public class SegregationAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    @ConditionalOnBean(JdbcTemplate.class)
    public SegregationRepository segregationRepository(
            JdbcTemplate jdbcTemplate,
            SegregationProperties properties) {
        return new SegregationRepository(jdbcTemplate, properties);
    }

    @Bean
    @ConditionalOnMissingBean
    @ConditionalOnBean(SegregationRepository.class)
    public SegregationService segregationService(
            SegregationRepository repository,
            CurrentUserProvider currentUserProvider) {
        return new SegregationServiceImpl(repository, currentUserProvider);
    }
}