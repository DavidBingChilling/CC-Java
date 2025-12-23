package com.example.medicalapi.dto.consultation;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Ligne de prescription.
 */
public record PrescriptionItemDto(
    @NotNull Long medicamentId,
    @NotBlank String dosage,
    @NotNull @Min(1) Integer dureeJours
) {}
