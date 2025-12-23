package com.example.medicalapi.entity;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Médecin.
 */
@Entity
@Table(name = "medecin",
    indexes = {
        @Index(name = "idx_medecin_nom", columnList = "nom"),
        @Index(name = "idx_medecin_matricule", columnList = "matricule")
    })
public class Medecin {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 120)
  private String nom;

  @Column(nullable = false, length = 120)
  private String prenom;

  @Column(nullable = false, unique = true, length = 40)
  private String matricule;

  @Column(nullable = false)
  private Instant createdAt = Instant.now();

  public Long getId() { return id; }
  public String getNom() { return nom; }
  public String getPrenom() { return prenom; }
  public String getMatricule() { return matricule; }
  public Instant getCreatedAt() { return createdAt; }

  public void setId(Long id) { this.id = id; }
  public void setNom(String nom) { this.nom = nom; }
  public void setPrenom(String prenom) { this.prenom = prenom; }
  public void setMatricule(String matricule) { this.matricule = matricule; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
