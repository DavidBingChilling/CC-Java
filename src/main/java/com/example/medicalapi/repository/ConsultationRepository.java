package com.example.medicalapi.repository;

import com.example.medicalapi.entity.Consultation;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Accès aux consultations.
 */
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

  /**
   * Liste des consultations d'un patient, pagination par token (id).
   */
  @Query("""
      SELECT c FROM Consultation c
      WHERE c.patient.id = :patientId
        AND (:afterId IS NULL OR c.id > :afterId)
      ORDER BY c.id ASC
      """)
  List<Consultation> findByPatientAfter(
      @Param("patientId") Long patientId,
      @Param("afterId") Long afterId,
      Pageable pageable);

  @EntityGraph(attributePaths = {
      "prescriptions",
      "prescriptions.medicament"
  })
  Optional<Consultation> findWithPrescriptionsById(Long id);
}
