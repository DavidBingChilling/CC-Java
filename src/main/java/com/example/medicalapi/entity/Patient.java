package com.example.medicalapi.entity;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Patient.
 */
@Entity
@Table(name = "patient",
    indexes = {
        @Index(name = "idx_patient_nom", columnList = "nom"),
        @Index(name = "idx_patient_nss", columnList = "numero_securite_sociale")
    })
public class Patient {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 120)
  private String nom;

  @Column(nullable = false, length = 120)
  private String prenom;

  @Column(name = "numero_securite_sociale", nullable = false, unique = true, length = 30)
  private String numeroSecuriteSociale;

  @Column(nullable = false)
  private Instant createdAt = Instant.now();

  public Long getId() { return id; }
  public String getNom() { return nom; }
  public String getPrenom() { return prenom; }
  public String getNumeroSecuriteSociale() { return numeroSecuriteSociale; }
  public Instant getCreatedAt() { return createdAt; }

  public void setId(Long id) { this.id = id; }
  public void setNom(String nom) { this.nom = nom; }
  public void setPrenom(String prenom) { this.prenom = prenom; }
  public void setNumeroSecuriteSociale(String numeroSecuriteSociale) { this.numeroSecuriteSociale = numeroSecuriteSociale; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
