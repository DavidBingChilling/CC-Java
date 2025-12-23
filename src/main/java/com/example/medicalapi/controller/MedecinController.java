package com.example.medicalapi.controller;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.medecin.CreateMedecinRequest;
import com.example.medicalapi.dto.medecin.MedecinDto;
import com.example.medicalapi.service.MedecinService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * API Médecins.
 */
@RestController
@RequestMapping("/api/medecins")
public class MedecinController {

  private final MedecinService service;

  public MedecinController(MedecinService service) {
    this.service = service;
  }

  @GetMapping
  public TokenPageResponse<MedecinDto> list(
      @RequestParam(required = false) String search,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String pageToken) {
    return service.list(search, size, pageToken);
  }

  @GetMapping("/{id}")
  public MedecinDto get(@PathVariable Long id) {
    return service.getById(id);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public MedecinDto create(@Valid @RequestBody CreateMedecinRequest request) {
    return service.create(request);
  }
}
