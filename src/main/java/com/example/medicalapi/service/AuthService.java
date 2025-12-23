package com.example.medicalapi.service;

import com.example.medicalapi.dto.auth.LoginRequest;
import com.example.medicalapi.dto.auth.LoginResponse;

/**
 * Authentification.
 */
public interface AuthService {
  LoginResponse login(LoginRequest request);
}
