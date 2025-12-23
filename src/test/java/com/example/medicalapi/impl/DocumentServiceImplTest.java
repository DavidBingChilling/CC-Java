package com.example.medicalapi.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.medicalapi.dto.document.DocumentDto;
import com.example.medicalapi.entity.Consultation;
import com.example.medicalapi.entity.ConsultationDocument;
import com.example.medicalapi.exception.NotFoundException;
import com.example.medicalapi.repository.ConsultationDocumentRepository;
import com.example.medicalapi.repository.ConsultationRepository;
import java.nio.file.Path;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

@ExtendWith(MockitoExtension.class)
class DocumentServiceImplTest {

  @Mock ConsultationRepository consultationRepo;
  @Mock ConsultationDocumentRepository documentRepo;

  @TempDir Path tempDir;

  @Test
  void upload_shouldStoreFileAndSaveMetadata() {
    DocumentServiceImpl service = new DocumentServiceImpl(
        consultationRepo,
        documentRepo,
        tempDir.toString()
    );

    Consultation c = new Consultation();
    c.setId(1L);

    when(consultationRepo.findById(1L)).thenReturn(java.util.Optional.of(c));

    // Simule la sauvegarde en base (on retourne un document avec un id)
    when(documentRepo.save(any(ConsultationDocument.class))).thenAnswer(inv -> {
      ConsultationDocument d = inv.getArgument(0);
      d.setId(42L);
      d.setUploadedAt(LocalDateTime.now());
      return d;
    });

    MockMultipartFile file = new MockMultipartFile(
        "file",
        "test.txt",
        "text/plain",
        "hello".getBytes()
    );

    DocumentDto dto = service.upload(1L, file);

    assertNotNull(dto);
    assertEquals(42L, dto.id());
    assertEquals("test.txt", dto.originalFilename());
    verify(documentRepo).save(any(ConsultationDocument.class));
  }

  @Test
  void upload_shouldThrowNotFoundIfConsultationMissing() {
    DocumentServiceImpl service = new DocumentServiceImpl(
        consultationRepo,
        documentRepo,
        tempDir.toString()
    );

    when(consultationRepo.findById(99L)).thenReturn(java.util.Optional.empty());

    MockMultipartFile file = new MockMultipartFile(
        "file",
        "test.txt",
        "text/plain",
        "hello".getBytes()
    );

    assertThrows(NotFoundException.class, () -> service.upload(99L, file));
  }
}
