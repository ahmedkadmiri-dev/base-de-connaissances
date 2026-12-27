package com.example.repositories;

import com.example.entities.Opportunity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class OpportunityRepositoryTest {

    @Autowired
    private OpportunityRepository opportunityRepository;

    @Test
    @DisplayName("findAll() doit retourner les 3 opportunités injectées par testdata.sql")
    void findAll_shouldReturnSeededOpportunities() {
        // Act
        var opportunities = opportunityRepository.findAll();

        // Assert
        assertThat(opportunities).hasSize(3);
        assertThat(opportunities)
                .extracting(Opportunity::getId)
                .containsExactlyInAnyOrder(
                        "006UE000004DqIBYA0",
                        "006UE000004DqIBYA1",
                        "006UE000004DqIBYA2"
                );
    }
}