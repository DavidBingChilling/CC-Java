package com.example.medicalapi.dto.consultation;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * Requête mise à jour prescription d'une consultation.
 */
public record PrescriptionUpdateRequest(
    @NotEmpty @Valid List<PrescriptionItemDto> items
) {}
