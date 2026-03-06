package com.example.productsapi.service;

import com.example.productsapi.dto.auth.LoginRequest;
import com.example.productsapi.dto.auth.LoginResponse;

/**
 * Contrato de autenticación.
 */
public interface AuthService {

  /**
   * Autentica y emite un JWT.
   *
   * @param request credenciales
   * @return token y metadata
   */
  LoginResponse login(LoginRequest request);
}
