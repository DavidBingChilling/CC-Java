package com.example.medicalapi.service.impl;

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
import com.example.medicalapi.mapper.ConsultationMapper;
import com.example.medicalapi.repository.ConsultationRepository;
import com.example.medicalapi.repository.MedicamentRepository;
import com.example.medicalapi.repository.MedecinRepository;
import com.example.medicalapi.repository.PatientRepository;
import com.example.medicalapi.repository.PrescriptionRepository;
import com.example.medicalapi.service.ConsultationService;
import com.example.medicalapi.util.PageTokenUtil;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implémentation Consultations.
 */
@Service
public class ConsultationServiceImpl implements ConsultationService {

  private static final int MAX_SIZE = 100;

  private final ConsultationRepository consultationRepo;
  private final PatientRepository patientRepo;
  private final MedecinRepository medecinRepo;
  private final MedicamentRepository medicamentRepo;
  private final PrescriptionRepository prescriptionRepo;

  public ConsultationServiceImpl(
      ConsultationRepository consultationRepo,
      PatientRepository patientRepo,
      MedecinRepository medecinRepo,
      MedicamentRepository medicamentRepo,
      PrescriptionRepository prescriptionRepo) {
    this.consultationRepo = consultationRepo;
    this.patientRepo = patientRepo;
    this.medecinRepo = medecinRepo;
    this.medicamentRepo = medicamentRepo;
    this.prescriptionRepo = prescriptionRepo;
  }

  @Override
  @Transactional(readOnly = true)
    // Cette méthode permet d'exécuter la fonction « listByPatient » du composant
  public TokenPageResponse<ConsultationDto> listByPatient(Long patientId, int size, String pageToken) {
    int pageSize = normalizeSize(size);
    Long afterId = PageTokenUtil.decode(pageToken);

    PageRequest pr = PageRequest.of(0, pageSize + 1, Sort.by("id").ascending());
    List<Consultation> rows = consultationRepo.findByPatientAfter(patientId, afterId, pr);

    boolean hasNext = rows.size() > pageSize;
    List<Consultation> page = hasNext ? rows.subList(0, pageSize) : rows;

    String nextToken = null;
    if (hasNext && !page.isEmpty()) {
      nextToken = PageTokenUtil.encode(page.get(page.size() - 1).getId());
    }

    return new TokenPageResponse<>(
        page.stream().map(ConsultationMapper::toDto).collect(Collectors.toList()),
        nextToken,
        pageSize
    );
  }

  @Override
  @Transactional
    // Cette méthode permet d'exécuter la fonction « create » du composant
  public ConsultationDto create(CreateOrUpdateConsultationRequest req) {
    validateFuture(req.dateHeure());

    Patient patient = patientRepo.findById(req.patientId())
        .orElseThrow(() -> new NotFoundException("Patient introuvable: " + req.patientId()));
    Medecin medecin = medecinRepo.findById(req.medecinId())
        .orElseThrow(() -> new NotFoundException("Médecin introuvable: " + req.medecinId()));

    Consultation c = new Consultation();
    c.setPatient(patient);
    c.setMedecin(medecin);
    c.setDateHeure(req.dateHeure());
    c.setMotif(req.motif());

    return ConsultationMapper.toDto(consultationRepo.save(c));
  }

  @Override
  @Transactional
    // Cette méthode permet d'exécuter la fonction « update » du composant
  public ConsultationDto update(Long id, CreateOrUpdateConsultationRequest req) {
    validateFuture(req.dateHeure());

    Consultation c = consultationRepo.findById(id)
        .orElseThrow(() -> new NotFoundException("Consultation introuvable: " + id));

    Patient patient = patientRepo.findById(req.patientId())
        .orElseThrow(() -> new NotFoundException("Patient introuvable: " + req.patientId()));
    Medecin medecin = medecinRepo.findById(req.medecinId())
        .orElseThrow(() -> new NotFoundException("Médecin introuvable: " + req.medecinId()));

    c.setPatient(patient);
    c.setMedecin(medecin);
    c.setDateHeure(req.dateHeure());
    c.setMotif(req.motif());

    return ConsultationMapper.toDto(consultationRepo.save(c));
  }

  @Override
  @Transactional
    // Cette méthode permet d'exécuter la fonction « delete » du composant
  public void delete(Long id) {
    if (!consultationRepo.existsById(id)) {
      throw new NotFoundException("Consultation introuvable: " + id);
    }
    prescriptionRepo.deleteByConsultation_Id(id);
    consultationRepo.deleteById(id);
  }

  @Override
  @Transactional(readOnly = true)
    // Cette méthode permet d'exécuter la fonction « listMedicaments » du composant
  public List<PrescribedMedicamentDto> listMedicaments(Long consultationId) {
    Consultation c = consultationRepo.findWithPrescriptionsById(consultationId)
        .orElseThrow(() -> new NotFoundException("Consultation introuvable: " + consultationId));

    return c.getPrescriptions().stream()
        .map(p -> new PrescribedMedicamentDto(
            p.getMedicament().getId(),
            p.getMedicament().getNom(),
            p.getDosage(),
            p.getDureeJours()))
        .collect(Collectors.toList());
  }

  @Override
  @Transactional
    // Cette méthode permet d'exécuter la fonction « updatePrescription » du composant
  public void updatePrescription(Long consultationId, PrescriptionUpdateRequest req) {
    Consultation c = consultationRepo.findById(consultationId)
        .orElseThrow(() -> new NotFoundException("Consultation introuvable: " + consultationId));

    // Remplacement complet: on supprime et on recrée
    prescriptionRepo.deleteByConsultation_Id(consultationId);

    List<Prescription> rows = new ArrayList<>();
    for (PrescriptionItemDto item : req.items()) {
      Medicament med = medicamentRepo.findById(item.medicamentId())
          .orElseThrow(() -> new NotFoundException("Médicament introuvable: " + item.medicamentId()));
      Prescription p = new Prescription();
      p.setConsultation(c);
      p.setMedicament(med);
      p.setDosage(item.dosage());
      p.setDureeJours(item.dureeJours());
      rows.add(p);
    }
    prescriptionRepo.saveAll(rows);
  }

    // Cette méthode permet d'exécuter la fonction « normalizeSize » du composant
  private static int normalizeSize(int size) {
    if (size <= 0) {
      return 10;
    }
    return Math.min(size, MAX_SIZE);
  }

    // Cette méthode permet d'exécuter la fonction « validateFuture » du composant
  private static void validateFuture(LocalDateTime dateHeure) {
    if (dateHeure == null) {
      throw new BadRequestException("dateHeure est requis.");
    }
    if (!dateHeure.isAfter(LocalDateTime.now())) {
      throw new BadRequestException("La consultation programmée doit être dans le futur.");
    }
  }
}
