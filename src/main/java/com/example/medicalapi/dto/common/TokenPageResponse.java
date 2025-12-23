package com.example.medicalapi.dto.common;

import java.util.List;

/**
 * Réponse paginée basée sur un token (cursor).
 *
 * @param items éléments de la page courante
 * @param nextPageToken token à fournir pour récupérer la page suivante (null si fin)
 * @param size taille demandée
 */
public record TokenPageResponse<T>(
    List<T> items,
    String nextPageToken,
    int size
) {}
