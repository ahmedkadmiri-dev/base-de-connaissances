package com.example.services.impl;

import com.example.entities.Opportunity;
import com.example.mappers.OpportunityMapper;
import com.example.mappers.OpportunityMapperImpl;
import com.example.records.OpportunityResponse;
import com.example.repositories.OpportunityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OpportunityServiceImplTest {

    @Mock
    private OpportunityRepository opportunityRepository;

    private OpportunityServiceImpl opportunityService;

    @BeforeEach
    void setUp() {
        OpportunityMapper opportunityMapper = new OpportunityMapperImpl();
        opportunityService = new OpportunityServiceImpl(opportunityRepository, opportunityMapper);
    }

    @Test
    @DisplayName("getOpportunities() doit retourner la liste mappée à partir de celle du repository")
    void getOpportunities_shouldReturnMappedListFromRepository() {
        // Arrange
        Opportunity entity = new Opportunity(
                "123",
                "Crédit entreprise",
                "DINS",
                new BigDecimal("250000.00"),
                "O",
                "contact@example.com"
        );
        when(opportunityRepository.findAll()).thenReturn(List.of(entity));

        // Act
        List<OpportunityResponse> result = opportunityService.getOpportunities();

        // Assert
        assertThat(result)
                .isNotNull()
                .hasSize(1);

        OpportunityResponse dto = result.getFirst();
        assertThat(dto.id()).isEqualTo("OPP_123");
        assertThat(dto.libelle()).isEqualTo("Crédit entreprise");
        assertThat(dto.statut()).isEqualTo("EN_COURS");
        assertThat(dto.montant()).isEqualByComparingTo("250000.00");
        assertThat(dto.multibancarise()).isTrue();
        assertThat(dto.email()).isEqualTo("contact@example.com");

        verify(opportunityRepository).findAll();
    }

    @Test
    @DisplayName("getOpportunities() doit retourner une liste vide quand le repository ne trouve aucune opportunité")
    void getOpportunities_shouldReturnEmptyListWhenRepositoryIsEmpty() {
        // Arrange
        when(opportunityRepository.findAll()).thenReturn(List.of());

        // Act
        List<OpportunityResponse> result = opportunityService.getOpportunities();

        // Assert
        assertThat(result).isEmpty();
        verify(opportunityRepository).findAll();
    }
}