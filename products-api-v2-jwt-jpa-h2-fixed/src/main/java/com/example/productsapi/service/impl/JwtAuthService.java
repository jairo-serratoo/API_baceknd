package com.example.productsapi.service.impl;

import com.example.productsapi.dto.auth.LoginRequest;
import com.example.productsapi.dto.auth.LoginResponse;
import com.example.productsapi.security.JwtService;
import com.example.productsapi.service.AuthService;
import org.springframework.stereotype.Service;

import java.time.Instant;

/**
 * Implementación TEST de autenticación.
 */
@Service
public class JwtAuthService implements AuthService {

  private final JwtService jwtService;

  public JwtAuthService(JwtService jwtService) {
    this.jwtService = jwtService;
  }

  @Override
  public LoginResponse login(LoginRequest request) {
    // TEST ONLY: en productivo aquí validarías contra un IdP/DB.
    String token = jwtService.issueToken(request.username(), "admin");
    return new LoginResponse(token, "Bearer", jwtService.ttlSeconds(), Instant.now());
  }
}
