package com.example.config;

import com.example.properties.ControllerLoggingProperties;
import com.example.properties.RepositoryLoggingProperties;
import com.example.properties.ServiceLoggingProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@AutoConfiguration
@EnableConfigurationProperties({
        ControllerLoggingProperties.class,
        ServiceLoggingProperties.class,
        RepositoryLoggingProperties.class
})
public class LoggingAutoConfiguration {
}