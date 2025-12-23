package com.example.medicalapi.dto.consultation;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Requête création/modification consultation.
 */
public record CreateOrUpdateConsultationRequest(
    @NotNull Long patientId,
    @NotNull Long medecinId,
    @NotNull LocalDateTime dateHeure,
    @Size(max = 1000) String motif
) {}
