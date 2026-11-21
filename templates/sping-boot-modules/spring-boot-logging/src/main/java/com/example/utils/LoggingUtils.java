package com.example.utils;

import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.util.Locale;

@Slf4j
@UtilityClass
public class LoggingUtils {

    public static void log(String level, String message, Object... arguments) {
        switch (level.toUpperCase(Locale.ROOT)) {
            case "TRACE" -> log.trace(message, arguments);
            case "DEBUG" -> log.debug(message, arguments);
            case "INFO"  -> log.info(message, arguments);
            case "WARN"  -> log.warn(message, arguments);
            case "ERROR" -> log.error(message, arguments);
            default -> throw new IllegalArgumentException(
                    "Unsupported logging level: " + level
            );
        }
    }
}