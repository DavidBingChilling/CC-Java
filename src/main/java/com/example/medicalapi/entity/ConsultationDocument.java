package com.example.medicalapi.entity;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Document (fichier) joint à une consultation.
 */
@Entity
@Table(name = "consultation_document")
public class ConsultationDocument {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "consultation_id", nullable = false)
  private Consultation consultation;

  @Column(nullable = false, length = 255)
  private String originalFilename;

  @Column(nullable = false, length = 255)
  private String storedFilename;

  @Column(nullable = false, length = 120)
  private String contentType;

  @Column(nullable = false)
  private Long sizeBytes;

  @Column(nullable = false)
  private Instant uploadedAt = Instant.now();

  public Long getId() { return id; }
  public Consultation getConsultation() { return consultation; }
  public String getOriginalFilename() { return originalFilename; }
  public String getStoredFilename() { return storedFilename; }
  public String getContentType() { return contentType; }
  public Long getSizeBytes() { return sizeBytes; }
  public Instant getUploadedAt() { return uploadedAt; }

  public void setId(Long id) { this.id = id; }
  public void setConsultation(Consultation consultation) { this.consultation = consultation; }
  public void setOriginalFilename(String originalFilename) { this.originalFilename = originalFilename; }
  public void setStoredFilename(String storedFilename) { this.storedFilename = storedFilename; }
  public void setContentType(String contentType) { this.contentType = contentType; }
  public void setSizeBytes(Long sizeBytes) { this.sizeBytes = sizeBytes; }
  public void setUploadedAt(Instant uploadedAt) { this.uploadedAt = uploadedAt; }
}
