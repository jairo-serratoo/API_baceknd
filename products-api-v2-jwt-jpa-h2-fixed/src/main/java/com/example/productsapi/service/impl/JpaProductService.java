package com.example.productsapi.service.impl;

import com.example.productsapi.dto.product.*;
import com.example.productsapi.exception.BadRequestException;
import com.example.productsapi.exception.NotFoundException;
import com.example.productsapi.model.Product;
import com.example.productsapi.repository.ProductRepository;
import com.example.productsapi.service.ProductService;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementación de ProductService basada en JPA.
 */
@Service
public class JpaProductService implements ProductService {

  private final ProductRepository repo;

  public JpaProductService(ProductRepository repo) {
    this.repo = repo;
  }

  @Override
  public ProductListDto list(int page, int limit, Optional<String> category,
                             Optional<BigDecimal> minPrice, Optional<BigDecimal> maxPrice,
                             String sort, String order) {

    if (page < 1) throw new BadRequestException("INVALID_PAGE", "page debe ser >= 1");
    if (limit < 1 || limit > 100) throw new BadRequestException("INVALID_LIMIT", "limit debe estar entre 1 y 100");

    Sort sortSpec = Sort.by(parseSortProperty(sort));
    sortSpec = "asc".equalsIgnoreCase(order) ? sortSpec.ascending() : sortSpec.descending();
    Pageable pageable = PageRequest.of(page - 1, limit, sortSpec);

    Specification<Product> spec = (root, query, cb) -> {
      List<Predicate> predicates = new ArrayList<>();

      category.map(String::trim)
          .filter(s -> !s.isBlank())
          .ifPresent(cat -> predicates.add(cb.equal(cb.lower(root.get("category")), cat.toLowerCase())));

      minPrice.ifPresent(min -> predicates.add(cb.greaterThanOrEqualTo(root.get("price"), min)));
      maxPrice.ifPresent(max -> predicates.add(cb.lessThanOrEqualTo(root.get("price"), max)));

      return cb.and(predicates.toArray(new Predicate[0]));
    };

    Page<Product> result = repo.findAll(spec, pageable);

    List<ProductDto> data = result.getContent().stream().map(this::toDto).toList();

    return new ProductListDto(
        data,
        new PaginationDto(page, result.getTotalPages(), result.getTotalElements(), limit)
    );
  }

  @Override
  public ProductDto getById(String productId) {
    Long id = parseId(productId);
    Product p = repo.findById(id).orElseThrow(() ->
        new NotFoundException("PRODUCT_NOT_FOUND", "El producto con ID especificado no existe"));
    return toDto(p);
  }

  @Override
  public ProductDto create(ProductInputDto input) {
    Product p = new Product();
    p.setName(input.name());
    p.setDescription(input.description());
    p.setPrice(input.price());
    p.setCategory(input.category());
    p.setStock(input.stock() == null ? 0 : input.stock());

    Product saved = repo.save(p);
    return toDto(saved);
  }

  @Override
  public ProductDto patch(String productId, ProductUpdateDto update) {
    Long id = parseId(productId);
    Product existing = repo.findById(id).orElseThrow(() ->
        new NotFoundException("PRODUCT_NOT_FOUND", "El producto con ID especificado no existe"));

    if (update.name() != null) existing.setName(update.name());
    if (update.description() != null) existing.setDescription(update.description());
    if (update.price() != null) existing.setPrice(update.price());
    if (update.category() != null) existing.setCategory(update.category());
    if (update.stock() != null) existing.setStock(update.stock());

    Product saved = repo.save(existing);
    return toDto(saved);
  }

  @Override
  public void delete(String productId) {
    Long id = parseId(productId);
    if (!repo.existsById(id)) {
      throw new NotFoundException("PRODUCT_NOT_FOUND", "El producto con ID especificado no existe");
    }
    repo.deleteById(id);
  }

  private Long parseId(String productId) {
    try {
      return Long.parseLong(productId);
    } catch (NumberFormatException e) {
      throw new BadRequestException("INVALID_PRODUCT_ID", "productId debe ser numérico");
    }
  }

  private String parseSortProperty(String sort) {
    return switch (sort) {
      case "name" -> "name";
      case "price" -> "price";
      case "createdAt" -> "createdAt";
      case "category" -> "category";
      default -> "createdAt";
    };
  }

  private ProductDto toDto(Product p) {
    return new ProductDto(
        String.valueOf(p.getId()),
        p.getName(),
        p.getDescription(),
        p.getPrice(),
        p.getCategory(),
        p.getStock(),
        Optional.ofNullable(p.getCreatedAt()).orElse(Instant.EPOCH),
        Optional.ofNullable(p.getUpdatedAt()).orElse(Instant.EPOCH)
    );
  }
}
