package com.example.productsapi.dto.product;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO de salida para Producto.
 */
public record ProductDto(
    String id,
    String name,
    String description,
    BigDecimal price,
    String category,
    Integer stock,
    Instant createdAt,
    Instant updatedAt
) {}
