package com.example.medicalapi.dto.medecin;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Requête de création d'un médecin.
 */
public record CreateMedecinRequest(
    @NotBlank @Size(max = 120) String nom,
    @NotBlank @Size(max = 120) String prenom,
    @NotBlank @Size(max = 50) String matricule
) {}
