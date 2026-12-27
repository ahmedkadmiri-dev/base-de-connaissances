package com.example.controllers;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class OpportunityControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /opportunities doit retourner les 3 opportunités seedées par testdata.sql, mappées en JSON")
    void getOpportunities_shouldReturnSeededOpportunitiesMappedToJson() throws Exception {
        mockMvc.perform(get("/opportunities"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[?(@.id == 'OPP_006UE000004DqIBYA0')].statut")
                        .value("EN_COURS"))
                .andExpect(jsonPath("$[?(@.id == 'OPP_006UE000004DqIBYA0')].multibancarise")
                        .value(true))
                .andExpect(jsonPath("$[?(@.id == 'OPP_006UE000004DqIBYA0')].libelle")
                        .value("Acquisition appartement"));
    }
}