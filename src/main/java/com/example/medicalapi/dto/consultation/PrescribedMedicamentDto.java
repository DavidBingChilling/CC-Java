package com.example.medicalapi.dto.consultation;

/**
 * Médicament prescrit pour une consultation.
 */
public record PrescribedMedicamentDto(
    Long medicamentId,
    String medicamentNom,
    String dosage,
    Integer dureeJours
) {}
