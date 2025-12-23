package com.example.medicalapi.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.patient.CreatePatientRequest;
import com.example.medicalapi.dto.patient.PatientDto;
import com.example.medicalapi.entity.Patient;
import com.example.medicalapi.exception.BadRequestException;
import com.example.medicalapi.exception.NotFoundException;
import com.example.medicalapi.repository.PatientRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;

@ExtendWith(MockitoExtension.class)
class PatientServiceImplTest {

  @Mock PatientRepository repo;

  @InjectMocks PatientServiceImpl service;

  @Test
  void list_shouldReturnPageAndNextTokenWhenMoreResults() {
    Patient p1 = new Patient(); p1.setId(1L);
    Patient p2 = new Patient(); p2.setId(2L); // extra row to create nextToken

    when(repo.searchAfter(any(), any(), any(PageRequest.class)))
        .thenReturn(List.of(p1, p2));

    TokenPageResponse<PatientDto> resp = service.list(null, 1, null);

    assertNotNull(resp);
    assertEquals(1, resp.items().size());
    assertNotNull(resp.nextPageToken());
  }

  @Test
  void create_shouldSaveAndReturnDto() {
    CreatePatientRequest req = new CreatePatientRequest();
    req.setNom("Dupont");
    req.setPrenom("Jean");
    req.setNumeroSecuriteSociale("123");

    Patient saved = new Patient();
    saved.setId(10L);
    saved.setNom("Dupont");
    saved.setPrenom("Jean");
    saved.setNumeroSecuriteSociale("123");

    when(repo.save(any(Patient.class))).thenReturn(saved);

    PatientDto dto = service.create(req);

    assertNotNull(dto);
    assertEquals(10L, dto.id());
    verify(repo).save(any(Patient.class));
  }

  @Test
  void create_shouldThrowBadRequestOnDuplicateNss() {
    CreatePatientRequest req = new CreatePatientRequest();
    req.setNom("Dupont");
    req.setPrenom("Jean");
    req.setNumeroSecuriteSociale("123");

    when(repo.save(any(Patient.class))).thenThrow(new DataIntegrityViolationException("duplicate"));

    assertThrows(BadRequestException.class, () -> service.create(req));
    verify(repo).save(any(Patient.class));
  }

  @Test
  void getById_shouldThrowNotFoundWhenMissing() {
    when(repo.findById(99L)).thenReturn(java.util.Optional.empty());

    assertThrows(NotFoundException.class, () -> service.getById(99L));
  }
}
