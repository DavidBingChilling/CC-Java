package com.example.medicalapi.entity;

import jakarta.persistence.*;

/**
 * Prescription : association Consultation <-> Medicament avec infos (dosage/durée).
 */
@Entity
@Table(
        name = "prescription",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_prescription_consult_medic",
                columnNames = {"consultation_id", "medicament_id"}
        )
)
public class Prescription {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "consultation_id", nullable = false)
  private Consultation consultation;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "medicament_id", nullable = false)
  private Medicament medicament;

  @Column(nullable = false, length = 120)
  private String dosage;

  @Column(nullable = false)
  private Integer dureeJours;

  public Long getId() { return id; }
  public Consultation getConsultation() { return consultation; }
  public Medicament getMedicament() { return medicament; }
  public String getDosage() { return dosage; }
  public Integer getDureeJours() { return dureeJours; }

  public void setId(Long id) { this.id = id; }
  public void setConsultation(Consultation consultation) { this.consultation = consultation; }
  public void setMedicament(Medicament medicament) { this.medicament = medicament; }
  public void setDosage(String dosage) { this.dosage = dosage; }
  public void setDureeJours(Integer dureeJours) { this.dureeJours = dureeJours; }
}
