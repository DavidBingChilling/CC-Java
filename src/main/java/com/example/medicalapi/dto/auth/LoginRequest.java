package com.example.medicalapi.dto.auth;

import jakarta.validation.constraints.NotBlank;

/**
 * Requête de login.
 */
public record LoginRequest(
    @NotBlank String username,
    @NotBlank String password
) {}
