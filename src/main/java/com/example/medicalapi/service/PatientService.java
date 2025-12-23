package com.example.medicalapi.service;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.patient.PatientDto;

/**
 * Patients.
 */
public interface PatientService {

  /**
   * Liste paginée par token.
   *
   * @param search filtre (nom ou NSS)
   * @param size taille de page (max conseillé: 100)
   * @param pageToken token renvoyé par l'appel précédent (null pour la 1ère page)
   */
  TokenPageResponse<PatientDto> list(String search, int size, String pageToken);

  PatientDto create(com.example.medicalapi.dto.patient.CreatePatientRequest request);

  PatientDto getById(Long id);
}
