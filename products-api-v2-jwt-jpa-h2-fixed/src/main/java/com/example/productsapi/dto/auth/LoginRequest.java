package com.example.productsapi.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request para autenticación.
 *
 * @param username usuario
 * @param password contraseña
 */
public record LoginRequest(
    @NotBlank @Size(min = 3, max = 100) String username,
    @NotBlank @Size(min = 8, max = 100) String password
) {}
