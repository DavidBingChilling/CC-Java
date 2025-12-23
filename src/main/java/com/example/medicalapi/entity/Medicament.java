package com.example.medicalapi.entity;

import jakarta.persistence.*;

/**
 * Médicament.
 */
@Entity
@Table(name = "medicament",
    indexes = {
        @Index(name = "idx_medicament_nom", columnList = "nom")
    })
public class Medicament {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 180)
  private String nom;

  @Column(length = 500)
  private String description;

  public Long getId() { return id; }
  public String getNom() { return nom; }
  public String getDescription() { return description; }

  public void setId(Long id) { this.id = id; }
  public void setNom(String nom) { this.nom = nom; }
  public void setDescription(String description) { this.description = description; }
}
