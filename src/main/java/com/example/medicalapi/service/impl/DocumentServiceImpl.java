package com.example.medicalapi.service.impl;

import com.example.medicalapi.dto.document.DocumentDto;
import com.example.medicalapi.entity.ConsultationDocument;
import com.example.medicalapi.exception.NotFoundException;
import com.example.medicalapi.repository.ConsultationDocumentRepository;
import com.example.medicalapi.repository.ConsultationRepository;
import com.example.medicalapi.service.DocumentService;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * Implémentation documents.
 */
@Service
@Transactional
public class DocumentServiceImpl implements DocumentService {

  private final ConsultationRepository consultationRepo;
  private final ConsultationDocumentRepository documentRepo;
  private final Path storageDir;

  public DocumentServiceImpl(
      ConsultationRepository consultationRepo,
      ConsultationDocumentRepository documentRepo,
      @Value("${app.storage.dir:./storage}") String storageDir
  ) {
    this.consultationRepo = consultationRepo;
    this.documentRepo = documentRepo;
    this.storageDir = Paths.get(storageDir);
  }

  @Override
    // Cette méthode permet d'exécuter la fonction « upload » du composant
  public DocumentDto upload(Long consultationId, MultipartFile file) {
    var consultation = consultationRepo.findById(consultationId)
        .orElseThrow(() -> new NotFoundException("Consultation introuvable: " + consultationId));

    try {
      Files.createDirectories(storageDir);
      String stored = UUID.randomUUID() + "_" + (file.getOriginalFilename() == null ? "file" : file.getOriginalFilename());
      Path target = storageDir.resolve(stored);
      Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

      ConsultationDocument doc = new ConsultationDocument();
      doc.setConsultation(consultation);
      doc.setOriginalFilename(file.getOriginalFilename() == null ? "file" : file.getOriginalFilename());
      doc.setStoredFilename(stored);
      doc.setContentType(file.getContentType() == null ? "application/octet-stream" : file.getContentType());
      doc.setSizeBytes(file.getSize());

      ConsultationDocument saved = documentRepo.save(doc);
      return new DocumentDto(saved.getId(), saved.getOriginalFilename(), saved.getContentType(), saved.getSizeBytes(), saved.getUploadedAt());
    } catch (IOException e) {
      throw new RuntimeException("Impossible d'enregistrer le fichier", e);
    }
  }
}
