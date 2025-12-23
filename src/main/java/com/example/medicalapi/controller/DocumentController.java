package com.example.medicalapi.controller;

import com.example.medicalapi.dto.document.DocumentDto;
import com.example.medicalapi.service.DocumentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;


/**
 * Documents.
 */
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/consultations/{consultationId}/documents")
@Tag(name = "Documents")
public class DocumentController {

  private final DocumentService service;

  public DocumentController(DocumentService service) {
    this.service = service;
  }

  @PostMapping(consumes = "multipart/form-data")
  public ResponseEntity<DocumentDto> upload(
      @PathVariable Long consultationId,
      @RequestPart("file") MultipartFile file
  ) {
    return ResponseEntity.ok(service.upload(consultationId, file));
  }
}
