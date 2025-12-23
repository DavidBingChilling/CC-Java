package com.example.medicalapi.dto.document;

import java.time.Instant;

/**
 * DTO Document.
 */
public record DocumentDto(
    Long id,
    String originalFilename,
    String contentType,
    Long sizeBytes,
    Instant uploadedAt
) {}
