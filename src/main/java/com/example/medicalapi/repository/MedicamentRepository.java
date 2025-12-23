package com.example.medicalapi.repository;

import com.example.medicalapi.entity.Medicament;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Accès aux médicaments.
 */
public interface MedicamentRepository extends JpaRepository<Medicament, Long> {
}
