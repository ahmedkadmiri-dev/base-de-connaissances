package com.example.controllers;

import com.example.records.OpportunityResponse;
import com.example.services.OpportunityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/opportunities")
@RequiredArgsConstructor
public class OpportunityController {

    private final OpportunityService opportunityService;

    @GetMapping
    public List<OpportunityResponse> getOpportunities() {

        return opportunityService.getOpportunities();
    }
}