package com.example.medicalapi.repository;

import com.example.medicalapi.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Accès aux prescriptions.
 */
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
  void deleteByConsultation_Id(Long consultationId);
}
