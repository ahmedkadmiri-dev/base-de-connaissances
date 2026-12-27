package com.example.controllers;

import com.example.records.OpportunityResponse;
import com.example.services.OpportunityService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import java.util.List;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;

@WebMvcTest(OpportunityController.class)
class OpportunityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OpportunityService opportunityService;

    @Test
    @DisplayName("GET /opportunities renvoie 200 et la liste JSON des opportunités")
    void getOpportunities_shouldReturn200WithJsonList() throws Exception {
        // Given
        OpportunityResponse opportunity = new OpportunityResponse(
                "OPP-001",
                "Crédit entreprise",
                "OUVERT",
                new BigDecimal("250000.00"),
                Boolean.TRUE,
                "contact@example.com"
        );
        when(opportunityService.getOpportunities()).thenReturn(List.of(opportunity));

        // When / Then : vraie requête HTTP simulée
        mockMvc.perform(get("/opportunities"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value("OPP-001"))
                .andExpect(jsonPath("$[0].libelle").value("Crédit entreprise"))
                .andExpect(jsonPath("$[0].statut").value("OUVERT"))
                .andExpect(jsonPath("$[0].montant").value(250000.00))
                .andExpect(jsonPath("$[0].multibancarise").value(true))
                .andExpect(jsonPath("$[0].email").value("contact@example.com"));

        verify(opportunityService).getOpportunities();
    }
}