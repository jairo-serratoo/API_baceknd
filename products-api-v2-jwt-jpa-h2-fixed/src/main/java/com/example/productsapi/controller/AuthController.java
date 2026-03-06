package com.example.productsapi.controller;

import com.example.productsapi.dto.auth.LoginRequest;
import com.example.productsapi.dto.auth.LoginResponse;
import com.example.productsapi.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * Controlador de autenticación.
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  /**
   * Autentica un usuario y retorna un JWT (TEST).
   *
   * @param req request de login
   * @param requestId correlación opcional
   * @return token JWT
   */
  @PostMapping("/login")
  public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req,
                                             @RequestHeader(value = "X-Request-ID", required = false) String requestId) {

    String rid = (requestId == null || requestId.isBlank())
        ? UUID.randomUUID().toString()
        : requestId;

    LoginResponse body = authService.login(req);

    return ResponseEntity.ok()
        .header("X-Request-ID", rid)
        .body(body);
  }
}
