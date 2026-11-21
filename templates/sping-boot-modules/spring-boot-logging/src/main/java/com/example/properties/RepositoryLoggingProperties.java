package com.example.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "logging.aspect.repository")
public class RepositoryLoggingProperties {

    private boolean enabled = true;

    private String level = "DEBUG";

    private boolean includeParameters = true;

    private int maxValueLength = 1000;
}