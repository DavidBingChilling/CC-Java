package com.example.medicalapi.service;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.medecin.MedecinDto;

/**
 * Médecins.
 */
public interface MedecinService {

  TokenPageResponse<MedecinDto> list(String search, int size, String pageToken);

  MedecinDto create(com.example.medicalapi.dto.medecin.CreateMedecinRequest request);

  MedecinDto getById(Long id);
}
