package com.example.medicalapi.mapper;

import com.example.medicalapi.dto.medecin.MedecinDto;
import com.example.medicalapi.entity.Medecin;

/**
 * Mapper Médecin.
 */
public final class MedecinMapper {
  private MedecinMapper() {}

  public static MedecinDto toDto(Medecin m) {
    return new MedecinDto(m.getId(), m.getNom(), m.getPrenom(), m.getMatricule());
  }
}
