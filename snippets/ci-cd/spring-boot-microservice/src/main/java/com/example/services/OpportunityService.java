package com.example.services;

import com.example.records.OpportunityResponse;
import java.util.List;

public interface OpportunityService {

    List<OpportunityResponse> getOpportunities();
}
