package com.example.medicalapi.controller;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.consultation.ConsultationDto;
import com.example.medicalapi.dto.consultation.CreateOrUpdateConsultationRequest;
import com.example.medicalapi.dto.consultation.PrescribedMedicamentDto;
import com.example.medicalapi.dto.consultation.PrescriptionUpdateRequest;
import com.example.medicalapi.service.ConsultationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * API Consultations.
 */
@RestController
@RequestMapping("/api")
public class ConsultationController {

  private final ConsultationService service;

  public ConsultationController(ConsultationService service) {
    this.service = service;
  }

  /**
   * Liste des consultations d'un patient avec pagination par token.
   */
  @GetMapping("/patients/{patientId}/consultations")
  public TokenPageResponse<ConsultationDto> listByPatient(
      @PathVariable Long patientId,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String pageToken) {
    return service.listByPatient(patientId, size, pageToken);
  }

  /**
   * Détail des médicaments prescrits dans une consultation.
   */
  @GetMapping("/consultations/{id}/medicaments")
  public List<PrescribedMedicamentDto> listMedicaments(@PathVariable Long id) {
    return service.listMedicaments(id);
  }

  /**
   * Créer une consultation programmée (doit être dans le futur).
   */
  @PostMapping("/consultations")
  @ResponseStatus(HttpStatus.CREATED)
  public ConsultationDto create(@Valid @RequestBody CreateOrUpdateConsultationRequest req) {
    return service.create(req);
  }

  /**
   * Modifier une consultation programmée (doit rester dans le futur).
   */
  @PutMapping("/consultations/{id}")
  public ConsultationDto update(
      @PathVariable Long id,
      @Valid @RequestBody CreateOrUpdateConsultationRequest req) {
    return service.update(id, req);
  }

  @DeleteMapping("/consultations/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }

  /**
   * Modifier la prescription d'une consultation (remplacement complet).
   */
  @PutMapping("/consultations/{id}/prescriptions")
  public ResponseEntity<Void> updatePrescription(
      @PathVariable Long id,
      @Valid @RequestBody PrescriptionUpdateRequest req) {
    service.updatePrescription(id, req);
    return ResponseEntity.noContent().build();
  }
}
