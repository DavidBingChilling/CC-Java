package com.example.medicalapi.dto.consultation;

import java.time.LocalDateTime;

/**
 * DTO Consultation (lecture).
 */
public record ConsultationDto(
    Long id,
    Long patientId,
    Long medecinId,
    LocalDateTime dateHeure,
    String motif
) {}
