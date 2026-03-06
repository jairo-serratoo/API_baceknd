package com.example.productsapi.dto.product;

import java.util.List;

/**
 * Lista paginada de productos.
 */
public record ProductListDto(
    List<ProductDto> data,
    PaginationDto pagination
) {}
