package com.example.productsapi.dto.product;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO para actualización parcial (PATCH).
 */
public record ProductUpdateDto(
    @Size(min = 1, max = 200) String name,
    @Size(max = 1000) String description,
    @DecimalMin(value = "0.0", inclusive = false) BigDecimal price,
    @Size(min = 1, max = 100) String category,
    @Min(0) Integer stock
) {}
