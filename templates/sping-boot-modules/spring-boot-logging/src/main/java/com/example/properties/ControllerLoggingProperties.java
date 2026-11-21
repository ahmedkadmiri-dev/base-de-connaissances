package com.example.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "logging.aspect.controller")
public class ControllerLoggingProperties {

    private boolean enabled = true;

    private String level = "INFO";

    private boolean includeRequestBody = true;

    private boolean includeResponseBody = true;

    private boolean includeHeaders = false;

    private int maxBodyLength = 5000;
}