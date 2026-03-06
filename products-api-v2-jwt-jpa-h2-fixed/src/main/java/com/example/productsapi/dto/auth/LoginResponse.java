package com.example.productsapi.dto.auth;

import java.time.Instant;

/**
 * Response de autenticación (JWT).
 *
 * @param access_token token de acceso
 * @param token_type tipo de token (Bearer)
 * @param expires_in expiración en segundos
 * @param issued_at fecha de emisión
 */
public record LoginResponse(
    String access_token,
    String token_type,
    long expires_in,
    Instant issued_at
) {}
