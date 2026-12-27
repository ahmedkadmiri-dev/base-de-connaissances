package com.example.services.impl;

import com.example.mappers.OpportunityMapper;
import com.example.records.OpportunityResponse;
import com.example.repositories.OpportunityRepository;
import com.example.services.OpportunityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OpportunityServiceImpl implements OpportunityService {

    private final OpportunityRepository opportunityRepository;
    private final OpportunityMapper opportunityMapper;

    public List<OpportunityResponse> getOpportunities() {
        return opportunityMapper.toDtos(
                opportunityRepository.findAll()
        );
    }
}