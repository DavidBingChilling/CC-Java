package com.example.medicalapi.repository;

import com.example.medicalapi.entity.ConsultationDocument;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Accès aux documents de consultation.
 */
public interface ConsultationDocumentRepository extends JpaRepository<ConsultationDocument, Long> {
}
