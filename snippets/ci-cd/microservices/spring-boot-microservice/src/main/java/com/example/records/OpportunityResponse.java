package com.example.records;

import java.math.BigDecimal;

public record OpportunityResponse(
        String id,
        String libelle,
        String statut,
        BigDecimal montant,
        Boolean multibancarise,
        String email
) {
}