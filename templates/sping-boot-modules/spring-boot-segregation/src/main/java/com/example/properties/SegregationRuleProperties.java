package com.example.properties;

import com.example.enums.SegregationType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SegregationRuleProperties {

    private SegregationType type = SegregationType.DIRECT;

    private String table;

    private String resourceColumn;

    private String userColumn;

    private SegregationJoinProperties join;
}