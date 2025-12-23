package com.example.medicalapi.service.impl;

import com.example.medicalapi.dto.common.TokenPageResponse;
import com.example.medicalapi.dto.patient.CreatePatientRequest;
import com.example.medicalapi.dto.patient.PatientDto;
import com.example.medicalapi.entity.Patient;
import com.example.medicalapi.exception.BadRequestException;
import com.example.medicalapi.exception.NotFoundException;
import com.example.medicalapi.mapper.PatientMapper;
import com.example.medicalapi.repository.PatientRepository;
import com.example.medicalapi.service.PatientService;
import com.example.medicalapi.util.PageTokenUtil;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

/**
 * Implémentation Patients.
 */
@Service
public class PatientServiceImpl implements PatientService {

  private static final int MAX_SIZE = 100;

  private final PatientRepository repo;

    // Cette méthode permet d'exécuter la fonction « PatientServiceImpl » du composant
  public PatientServiceImpl(PatientRepository repo) {
    this.repo = repo;
  }

  @Override
    // Cette méthode permet d'exécuter la fonction « list » du composant
  public TokenPageResponse<PatientDto> list(String search, int size, String pageToken) {
    int pageSize = normalizeSize(size);
    Long afterId = PageTokenUtil.decode(pageToken);

    // +1 pour savoir s'il y a une page suivante
    PageRequest pr = PageRequest.of(0, pageSize + 1, Sort.by("id").ascending());
    List<Patient> rows = repo.searchAfter(blankToNull(search), afterId, pr);

    boolean hasNext = rows.size() > pageSize;
    List<Patient> page = hasNext ? rows.subList(0, pageSize) : rows;

    String nextToken = null;
    if (hasNext && !page.isEmpty()) {
      nextToken = PageTokenUtil.encode(page.get(page.size() - 1).getId());
    }

    return new TokenPageResponse<>(
        page.stream().map(PatientMapper::toDto).collect(Collectors.toList()),
        nextToken,
        pageSize
    );
  }

  @Override
    // Cette méthode permet d'exécuter la fonction « create » du composant
  public PatientDto create(CreatePatientRequest request) {
    try {
      Patient p = PatientMapper.fromCreate(request);
      Patient saved = repo.save(p);
      return PatientMapper.toDto(saved);
    } catch (DataIntegrityViolationException ex) {
      // NSS unique
      throw new BadRequestException("Le numéro de sécurité sociale existe déjà.");
    }
  }

  @Override
    // Cette méthode permet d'exécuter la fonction « getById » du composant
  public PatientDto getById(Long id) {
    Patient p = repo.findById(id)
        .orElseThrow(() -> new NotFoundException("Patient introuvable: " + id));
    return PatientMapper.toDto(p);
  }

    // Cette méthode permet d'exécuter la fonction « normalizeSize » du composant
  private static int normalizeSize(int size) {
    if (size <= 0) {
      return 10;
    }
    return Math.min(size, MAX_SIZE);
  }

    // Cette méthode permet d'exécuter la fonction « blankToNull » du composant
  private static String blankToNull(String s) {
    return (s == null || s.isBlank()) ? null : s.trim();
  }
}
