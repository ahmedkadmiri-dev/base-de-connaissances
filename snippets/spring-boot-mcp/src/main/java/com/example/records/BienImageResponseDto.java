package com.example.records;

public record BienImageResponseDto(
        Long id,
        String fileName,
        String objectName,
        String contentType,
        Long size,
        String showUrl,
        String downloadUrl
) {}