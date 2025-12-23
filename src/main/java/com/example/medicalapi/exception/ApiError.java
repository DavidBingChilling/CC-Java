package com.example.medicalapi.exception;

import java.time.Instant;

/**
 * Format d'erreur API.
 */
public record ApiError(
    Instant timestamp,
    int status,
    String error,
    String message,
    String path
) {}
