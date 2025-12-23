package com.example.medicalapi.controller;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.patient.CreatePatientRequest;
import com.example.medicalapi.dto.patient.PatientDto;
import com.example.medicalapi.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * API Patients.
 */
@RestController
@RequestMapping("/api/patients")
public class PatientController {

  private final PatientService service;

  public PatientController(PatientService service) {
    this.service = service;
  }

  /**
   * Liste paginée par token.
   *
   * <p>1ère page: sans pageToken. Page suivante: réutiliser nextPageToken.</p>
   */
  @GetMapping
  public TokenPageResponse<PatientDto> list(
      @RequestParam(required = false) String search,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String pageToken) {
    return service.list(search, size, pageToken);
  }

  @GetMapping("/{id}")
  public PatientDto get(@PathVariable Long id) {
    return service.getById(id);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public PatientDto create(@Valid @RequestBody CreatePatientRequest request) {
    return service.create(request);
  }
}
