package com.example.productsapi.service;

import com.example.productsapi.dto.product.*;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Contrato de negocio para productos.
 */
public interface ProductService {

  /**
   * Lista productos con paginación, filtros y orden.
   */
  ProductListDto list(int page, int limit, Optional<String> category,
                      Optional<BigDecimal> minPrice, Optional<BigDecimal> maxPrice,
                      String sort, String order);

  /**
   * Obtiene un producto por ID.
   */
  ProductDto getById(String productId);

  /**
   * Crea un producto.
   */
  ProductDto create(ProductInputDto input);

  /**
   * Actualiza parcialmente un producto (PATCH).
   */
  ProductDto patch(String productId, ProductUpdateDto update);

  /**
   * Elimina un producto.
   */
  void delete(String productId);
}
