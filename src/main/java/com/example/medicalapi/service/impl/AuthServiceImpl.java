package com.example.medicalapi.service.impl;

import com.example.medicalapi.dto.auth.LoginRequest;
import com.example.medicalapi.dto.auth.LoginResponse;
import com.example.medicalapi.security.JwtService;
import com.example.medicalapi.service.AuthService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

/**
 * Implémentation Auth.
 */
@Service
public class AuthServiceImpl implements AuthService {

  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;

    // Cette méthode permet d'exécuter la fonction « AuthServiceImpl » du composant
  public AuthServiceImpl(AuthenticationManager authenticationManager, JwtService jwtService) {
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
  }

  @Override
    // Cette méthode permet d'exécuter la fonction « login » du composant
  public LoginResponse login(LoginRequest request) {
    Authentication auth = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(request.username(), request.password())
    );

    List<String> roles = auth.getAuthorities().stream()
        .map(a -> a.getAuthority())
        .collect(Collectors.toList());

    String token = jwtService.generateToken(request.username(), roles);
    return new LoginResponse(token);
  }
}
