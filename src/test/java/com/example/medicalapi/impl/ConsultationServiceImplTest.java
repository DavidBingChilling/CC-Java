package com.example.medicalapi.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.consultation.ConsultationDto;
import com.example.medicalapi.dto.consultation.CreateOrUpdateConsultationRequest;
import com.example.medicalapi.dto.consultation.PrescribedMedicamentDto;
import com.example.medicalapi.dto.consultation.PrescriptionItemDto;
import com.example.medicalapi.dto.consultation.PrescriptionUpdateRequest;
import com.example.medicalapi.entity.Consultation;
import com.example.medicalapi.entity.Medicament;
import com.example.medicalapi.entity.Medecin;
import com.example.medicalapi.entity.Patient;
import com.example.medicalapi.entity.Prescription;
import com.example.medicalapi.exception.BadRequestException;
import com.example.medicalapi.exception.NotFoundException;
import com.example.medicalapi.repository.ConsultationRepository;
import com.example.medicalapi.repository.MedicamentRepository;
import com.example.medicalapi.repository.MedecinRepository;
import com.example.medicalapi.repository.PatientRepository;
import com.example.medicalapi.repository.PrescriptionRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;

@ExtendWith(MockitoExtension.class)
class ConsultationServiceImplTest {

  @Mock ConsultationRepository consultationRepo;
  @Mock PatientRepository patientRepo;
  @Mock MedecinRepository medecinRepo;
  @Mock MedicamentRepository medicamentRepo;
  @Mock PrescriptionRepository prescriptionRepo;

  @InjectMocks ConsultationServiceImpl service;

  @Test
  void listByPatient_shouldReturnNextTokenWhenMoreResults() {
    Consultation c1 = new Consultation(); c1.setId(1L);
    Consultation c2 = new Consultation(); c2.setId(2L);

    when(consultationRepo.searchAfterByPatient(eq(10L), any(), any(PageRequest.class)))
        .thenReturn(List.of(c1, c2));

    TokenPageResponse<ConsultationDto> resp = service.listByPatient(10L, 1, null);

    assertNotNull(resp);
    assertEquals(1, resp.items().size());
    assertNotNull(resp.nextPageToken());
  }

  @Test
  void create_shouldValidateFutureAndSave() {
    Patient p = new Patient(); p.setId(1L);
    Medecin m = new Medecin(); m.setId(2L);

    when(patientRepo.findById(1L)).thenReturn(java.util.Optional.of(p));
    when(medecinRepo.findById(2L)).thenReturn(java.util.Optional.of(m));

    Consultation saved = new Consultation();
    saved.setId(100L);
    saved.setPatient(p);
    saved.setMedecin(m);
    saved.setDateHeure(LocalDateTime.now().plusDays(1));

    when(consultationRepo.save(any(Consultation.class))).thenReturn(saved);

    CreateOrUpdateConsultationRequest req = new CreateOrUpdateConsultationRequest(
        1L, 2L, LocalDateTime.now().plusDays(1), "Contrôle"
    );

    ConsultationDto dto = service.create(req);

    assertNotNull(dto);
    verify(consultationRepo).save(any(Consultation.class));
  }

  @Test
  void create_shouldThrowBadRequestWhenPastDate() {
    CreateOrUpdateConsultationRequest req = new CreateOrUpdateConsultationRequest(
        1L, 2L, LocalDateTime.now().minusDays(1), "Contrôle"
    );

    assertThrows(BadRequestException.class, () -> service.create(req));
    verifyNoInteractions(patientRepo, medecinRepo, consultationRepo);
  }

  @Test
  void delete_shouldThrowNotFoundIfMissing() {
    when(consultationRepo.existsById(99L)).thenReturn(false);
    assertThrows(NotFoundException.class, () -> service.delete(99L));
  }

  @Test
  void delete_shouldDeletePrescriptionsThenConsultation() {
    when(consultationRepo.existsById(5L)).thenReturn(true);

    service.delete(5L);

    verify(prescriptionRepo).deleteByConsultation_Id(5L);
    verify(consultationRepo).deleteById(5L);
  }

  @Test
  void listMedicaments_shouldMapFromPrescriptions() {
    Medicament med = new Medicament();
    med.setId(7L);
    med.setNom("Doliprane");

    Prescription pr = new Prescription();
    pr.setMedicament(med);
    pr.setDosage("500mg");
    pr.setDureeJours(3);

    Consultation c = new Consultation();
    c.setId(1L);
    c.setPrescriptions(List.of(pr));

    when(consultationRepo.findWithPrescriptionsById(1L)).thenReturn(java.util.Optional.of(c));

    List<PrescribedMedicamentDto> list = service.listMedicaments(1L);

    assertEquals(1, list.size());
    assertEquals(7L, list.get(0).medicamentId());
  }

  @Test
  void updatePrescription_shouldReplaceAndSaveAll() {
    Consultation c = new Consultation(); c.setId(1L);
    when(consultationRepo.findById(1L)).thenReturn(java.util.Optional.of(c));

    Medicament m1 = new Medicament(); m1.setId(10L); m1.setNom("M1");
    when(medicamentRepo.findById(10L)).thenReturn(java.util.Optional.of(m1));

    PrescriptionItemDto item = new PrescriptionItemDto(10L, "1/jour", 5);
    PrescriptionUpdateRequest req = new PrescriptionUpdateRequest(List.of(item));

    service.updatePrescription(1L, req);

    verify(prescriptionRepo).deleteByConsultation_Id(1L);

    ArgumentCaptor<List<Prescription>> captor = ArgumentCaptor.forClass(List.class);
    verify(prescriptionRepo).saveAll(captor.capture());
    assertEquals(1, captor.getValue().size());
    assertEquals("1/jour", captor.getValue().get(0).getDosage());
  }
}
