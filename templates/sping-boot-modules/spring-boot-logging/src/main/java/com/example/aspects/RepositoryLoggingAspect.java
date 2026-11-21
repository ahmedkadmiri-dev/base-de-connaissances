
package com.example.aspects;

import com.example.properties.RepositoryLoggingProperties;
import com.example.providers.ContextProvider;
import com.example.utils.LoggingSanitizer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import static com.example.utils.LoggingUtils.log;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class RepositoryLoggingAspect {

    private final ContextProvider traceContextProvider;
    private final RepositoryLoggingProperties properties;
    private final LoggingSanitizer sanitizer;

    @Around("@within(org.springframework.stereotype.Repository)")
    public Object logRepositoryExecution(ProceedingJoinPoint joinPoint) throws Throwable {

        if (!properties.isEnabled()) {
            return joinPoint.proceed();
        }

        long startTime = System.currentTimeMillis();

        String className = joinPoint.getSignature()
                .getDeclaringType()
                .getSimpleName();

        String methodName = joinPoint.getSignature().getName();

        String traceId = traceContextProvider.getTraceId();
        String idempotencyKey = traceContextProvider.getIdempotencyKey();

        // Repository START
        if (properties.isIncludeParameters()) {
            log(
                    properties.getLevel(),
                    "REPOSITORY START | traceId={} | idempotencyKey={} | repository={} | method={} | input={}",
                    traceId,
                    idempotencyKey,
                    className,
                    methodName,
                    sanitizer.sanitize(joinPoint.getArgs(), properties.getMaxValueLength())
            );
        } else {
            log(
                    properties.getLevel(),
                    "REPOSITORY START | traceId={} | idempotencyKey={} | repository={} | method={}",
                    traceId,
                    idempotencyKey,
                    className,
                    methodName
            );
        }

        try {
            Object result = joinPoint.proceed();

            long duration = System.currentTimeMillis() - startTime;

            // Repository SUCCESS
            log(
                    properties.getLevel(),
                    "REPOSITORY SUCCESS | traceId={} | idempotencyKey={} | repository={} | method={} | duration={}ms",
                    traceId,
                    idempotencyKey,
                    className,
                    methodName,
                    duration
            );

            return result;

        } catch (Throwable exception) {

            long duration = System.currentTimeMillis() - startTime;


            log(
                    "ERROR",
                    "REPOSITORY ERROR | traceId={} | idempotencyKey={} | repository={} | method={} | duration={}ms | exception={} | message={}",
                    traceId,
                    idempotencyKey,
                    className,
                    methodName,
                    duration,
                    exception.getClass().getSimpleName(),
                    exception.getMessage()
            );

            throw exception;
        }
    }
}