package com.example.medicalapi.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Consultation (programmée à une date future pour pouvoir être modifiée/supprimée).
 */
@Entity
@Table(name = "consultation",
    indexes = {
        @Index(name = "idx_consultation_patient", columnList = "patient_id"),
        @Index(name = "idx_consultation_date", columnList = "date_heure")
    })
public class Consultation {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "patient_id", nullable = false)
  private Patient patient;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "medecin_id", nullable = false)
  private Medecin medecin;

  @Column(name = "date_heure", nullable = false)
  private LocalDateTime dateHeure;

  @Column(length = 1000)
  private String motif;

  @Column(nullable = false)
  private Instant createdAt = Instant.now();

  @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Prescription> prescriptions = new ArrayList<>();

  @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<ConsultationDocument> documents = new ArrayList<>();

  public Long getId() { return id; }
  public Patient getPatient() { return patient; }
  public Medecin getMedecin() { return medecin; }
  public LocalDateTime getDateHeure() { return dateHeure; }
  public String getMotif() { return motif; }
  public Instant getCreatedAt() { return createdAt; }
  public List<Prescription> getPrescriptions() { return prescriptions; }
  public List<ConsultationDocument> getDocuments() { return documents; }

  public void setId(Long id) { this.id = id; }
  public void setPatient(Patient patient) { this.patient = patient; }
  public void setMedecin(Medecin medecin) { this.medecin = medecin; }
  public void setDateHeure(LocalDateTime dateHeure) { this.dateHeure = dateHeure; }
  public void setMotif(String motif) { this.motif = motif; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
