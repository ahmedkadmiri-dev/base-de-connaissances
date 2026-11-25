package com.example.properties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SegregationJoinProperties {

    private String table;

    private String resourceForeignKey;

    private String userIdColumn;

    private String userColumn;
}