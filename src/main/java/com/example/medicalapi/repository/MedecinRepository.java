package com.example.medicalapi.repository;

import com.example.medicalapi.entity.Medecin;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Accès aux médecins.
 */
public interface MedecinRepository extends JpaRepository<Medecin, Long> {

  @Query("""
      SELECT m FROM Medecin m
      WHERE (:search IS NULL OR LOWER(m.nom) LIKE LOWER(CONCAT('%', :search, '%'))
         OR m.matricule LIKE CONCAT('%', :search, '%'))
        AND (:afterId IS NULL OR m.id > :afterId)
      ORDER BY m.id ASC
      """)
  List<Medecin> searchAfter(
      @Param("search") String search,
      @Param("afterId") Long afterId,
      Pageable pageable);
}
