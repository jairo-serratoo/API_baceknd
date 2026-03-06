package com.example.productsapi.controller;

import com.example.productsapi.dto.product.*;
import com.example.productsapi.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.net.URI;
import java.util.Optional;
import java.util.UUID;

/**
 * Controlador REST para productos.
 */
@RestController
@RequestMapping("/products")
public class ProductController {

  private final ProductService service;

  public ProductController(ProductService service) {
    this.service = service;
  }

  /**
   * Lista paginada de productos con filtros y orden.
   */
  @GetMapping
  public ResponseEntity<ProductListDto> list(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int limit,
      @RequestParam Optional<String> category,
      @RequestParam Optional<BigDecimal> minPrice,
      @RequestParam Optional<BigDecimal> maxPrice,
      @RequestParam(defaultValue = "createdAt") String sort,
      @RequestParam(defaultValue = "desc") String order,
      @RequestHeader(value = "X-Request-ID", required = false) String requestId
  ) {
    String rid = (requestId == null || requestId.isBlank()) ? UUID.randomUUID().toString() : requestId;

    ProductListDto body = service.list(page, limit, category, minPrice, maxPrice, sort, order);
    return ResponseEntity.ok().header("X-Request-ID", rid).body(body);
  }

  /**
   * Obtiene producto por ID.
   */
  @GetMapping("/{productId}")
  public ResponseEntity<ProductDto> getById(
      @PathVariable @Pattern(regexp = "^[0-9]+$", message = "productId debe ser numérico") String productId,
      @RequestHeader(value = "X-Request-ID", required = false) String requestId
  ) {
    String rid = (requestId == null || requestId.isBlank()) ? UUID.randomUUID().toString() : requestId;

    ProductDto body = service.getById(productId);
    return ResponseEntity.ok().header("X-Request-ID", rid).body(body);
  }

  /**
   * Crea un producto.
   */
  @PostMapping
  public ResponseEntity<ProductDto> create(
      @Valid @RequestBody ProductInputDto input,
      @RequestHeader(value = "X-Request-ID", required = false) String requestId
  ) {
    String rid = (requestId == null || requestId.isBlank()) ? UUID.randomUUID().toString() : requestId;

    ProductDto created = service.create(input);
    String location = "/v1/products/" + created.id();

    return ResponseEntity.created(URI.create(location))
        .header("X-Request-ID", rid)
        .header("Location", location)
        .body(created);
  }

  /**
   * Actualiza parcialmente un producto (PATCH).
   */
  @PatchMapping("/{productId}")
  public ResponseEntity<ProductDto> patch(
      @PathVariable @Pattern(regexp = "^[0-9]+$", message = "productId debe ser numérico") String productId,
      @Valid @RequestBody ProductUpdateDto update,
      @RequestHeader(value = "X-Request-ID", required = false) String requestId
  ) {
    String rid = (requestId == null || requestId.isBlank()) ? UUID.randomUUID().toString() : requestId;

    ProductDto updated = service.patch(productId, update);
    return ResponseEntity.ok().header("X-Request-ID", rid).body(updated);
  }

  /**
   * Elimina un producto.
   */
  @DeleteMapping("/{productId}")
  public ResponseEntity<Void> delete(
      @PathVariable @Pattern(regexp = "^[0-9]+$", message = "productId debe ser numérico") String productId,
      @RequestHeader(value = "X-Request-ID", required = false) String requestId
  ) {
    String rid = (requestId == null || requestId.isBlank()) ? UUID.randomUUID().toString() : requestId;

    service.delete(productId);
    return ResponseEntity.noContent().header("X-Request-ID", rid).build();
  }
}
