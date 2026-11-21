package com.example.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "logging.aspect.service")
public class ServiceLoggingProperties {

    private boolean enabled = true;

    private String level = "DEBUG";

    private boolean includeParameters = true;

    private boolean includeResult = true;

    private int maxValueLength = 2000;
}