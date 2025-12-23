package com.example.medicalapi.mapper;

import com.example.medicalapi.dto.consultation.ConsultationDto;
import com.example.medicalapi.entity.Consultation;

/**
 * Mapper Consultation.
 */
public final class ConsultationMapper {
  private ConsultationMapper() {}

  public static ConsultationDto toDto(Consultation c) {
    return new ConsultationDto(
        c.getId(),
        c.getPatient().getId(),
        c.getMedecin().getId(),
        c.getDateHeure(),
        c.getMotif()
    );
  }
}
