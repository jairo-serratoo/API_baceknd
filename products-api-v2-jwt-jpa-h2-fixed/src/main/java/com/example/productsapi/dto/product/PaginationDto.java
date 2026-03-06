package com.example.productsapi.dto.product;

/**
 * Metadata de paginación.
 */
public record PaginationDto(
    int currentPage,
    int totalPages,
    long totalItems,
    int itemsPerPage
) {}
