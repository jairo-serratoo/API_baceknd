package com.example.productsapi.dto.error;

import java.time.Instant;
import java.util.Map;

/**
 * Error estándar del API.
 *
 * @param code código de error
 * @param message mensaje
 * @param details detalles opcionales
 * @param timestamp fecha/hora
 * @param path ruta solicitada
 */
public record ApiError(
    String code,
    String message,
    Map<String, Object> details,
    Instant timestamp,
    String path
) {}
