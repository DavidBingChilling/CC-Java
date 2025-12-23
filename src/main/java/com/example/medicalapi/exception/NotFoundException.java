package com.example.medicalapi.exception;

/**
 * Ressource non trouvée.
 */
public class NotFoundException extends RuntimeException {
  public NotFoundException(String message) {
    super(message);
  }
}
