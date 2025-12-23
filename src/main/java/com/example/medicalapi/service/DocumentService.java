package com.example.medicalapi.service;

import com.example.medicalapi.dto.document.DocumentDto;
import org.springframework.web.multipart.MultipartFile;

/**
 * Documents de consultation.
 */
public interface DocumentService {
  DocumentDto upload(Long consultationId, MultipartFile file);
}
