package com.example.services.impl;

import com.example.context.CurrentPrincipal;
import com.example.properties.SegregationProperties;
import com.example.repositories.SegregationRepository;
import com.example.services.SegregationService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SegregationServiceImpl implements SegregationService {

    private final SegregationRepository segregationRepository;
    private final SegregationProperties properties;

    @Override
    public boolean isAuthorized(String resource, Object resourceId) {

        if (resourceId == null) {
            return false;
        }

        String userIdentifier = CurrentPrincipal
                .getClaim(properties.getUserClaim())
                .filter(claim -> !claim.isBlank())
                .orElse(null);

        if (userIdentifier == null) {
            return false;
        }

        return segregationRepository.existsByResourceAndUser(
                resource,
                resourceId,
                userIdentifier
        );
    }
}