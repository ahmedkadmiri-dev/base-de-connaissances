package com.example.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@ConfigurationProperties(prefix = "segregation")
public class SegregationProperties {

    private boolean enabled = true;

    private String userClaim = "cin";

    private Map<String, SegregationRuleProperties> rules = new HashMap<>();
}