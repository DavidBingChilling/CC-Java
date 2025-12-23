package com.example.medicalapi.exception;

/**
 * Requête invalide.
 */
public class BadRequestException extends RuntimeException {
  public BadRequestException(String message) {
    super(message);
  }
}
