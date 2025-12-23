package com.example.medicalapi.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.medicalapi.dto.auth.LoginRequest;
import com.example.medicalapi.dto.auth.LoginResponse;
import com.example.medicalapi.security.JwtService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

  @Mock AuthenticationManager authenticationManager;
  @Mock JwtService jwtService;

  @InjectMocks AuthServiceImpl authService;

  @Test
  void login_shouldAuthenticateAndReturnJwt() {
    LoginRequest req = new LoginRequest("admin", "admin123");

    Authentication auth = mock(Authentication.class);
    when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
        .thenReturn(auth);

    when(auth.getAuthorities()).thenReturn(List.of(
        new SimpleGrantedAuthority("ROLE_ADMIN"),
        new SimpleGrantedAuthority("ROLE_USER")
    ));

    when(jwtService.generateToken(eq("admin"), anyList())).thenReturn("jwt-token");

    LoginResponse resp = authService.login(req);

    assertNotNull(resp);
    assertEquals("jwt-token", resp.token());
    verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
    verify(jwtService).generateToken(eq("admin"), anyList());
  }
}
