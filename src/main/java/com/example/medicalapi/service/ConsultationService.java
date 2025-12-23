package com.example.medicalapi.service;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.consultation.ConsultationDto;
import com.example.medicalapi.dto.consultation.CreateOrUpdateConsultationRequest;
import com.example.medicalapi.dto.consultation.PrescribedMedicamentDto;
import com.example.medicalapi.dto.consultation.PrescriptionUpdateRequest;
import java.util.List;

/**
 * Consultations.
 */
public interface ConsultationService {

  TokenPageResponse<ConsultationDto> listByPatient(Long patientId, int size, String pageToken);

  ConsultationDto create(CreateOrUpdateConsultationRequest req);

  ConsultationDto update(Long id, CreateOrUpdateConsultationRequest req);

  void delete(Long id);

  List<PrescribedMedicamentDto> listMedicaments(Long consultationId);

  void updatePrescription(Long consultationId, PrescriptionUpdateRequest req);
}
