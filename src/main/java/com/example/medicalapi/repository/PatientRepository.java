package com.example.medicalapi.repository;

import com.example.medicalapi.entity.Patient;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Accès aux patients.
 */
public interface PatientRepository extends JpaRepository<Patient, Long> {

  /**
   * Recherche paginée par cursor (id).
   *
   * <p>Ne pas exposer Pageable côté API pour éviter "sort=[]" dans Swagger.</p>
   */
  @Query("""
      SELECT p FROM Patient p
      WHERE (:search IS NULL OR LOWER(p.nom) LIKE LOWER(CONCAT('%', :search, '%'))
         OR p.numeroSecuriteSociale LIKE CONCAT('%', :search, '%'))
        AND (:afterId IS NULL OR p.id > :afterId)
      ORDER BY p.id ASC
      """)
  List<Patient> searchAfter(
      @Param("search") String search,
      @Param("afterId") Long afterId,
      Pageable pageable);
}
