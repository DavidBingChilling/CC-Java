package com.example.medicalapi.mapper;

import com.example.medicalapi.dto.patient.CreatePatientRequest;
import com.example.medicalapi.dto.patient.PatientDto;
import com.example.medicalapi.entity.Patient;

public class PatientMapper {

  private PatientMapper() {}

  // ENTITY → DTO
  public static PatientDto toDto(Patient patient) {
    return new PatientDto(
            patient.getId(),
            patient.getNom(),
            patient.getPrenom(),
            patient.getNumeroSecuriteSociale()
    );
  }

  // CREATE DTO → ENTITY
  public static Patient fromCreate(CreatePatientRequest request) {
    Patient patient = new Patient();
    patient.setNom(request.getNom());
    patient.setPrenom(request.getPrenom());
    patient.setNumeroSecuriteSociale(request.getNumeroSecuriteSociale());
    return patient;
  }
}
