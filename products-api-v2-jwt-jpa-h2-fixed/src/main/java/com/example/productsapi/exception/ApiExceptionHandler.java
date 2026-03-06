package com.example.productsapi.exception;

import com.example.productsapi.dto.error.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

/**
 * Manejador global de excepciones para estandarizar errores.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<ApiError> handleNotFound(NotFoundException ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiError(
        ex.getCode(),
        ex.getMessage(),
        null,
        Instant.now(),
        req.getRequestURI()
    ));
  }

  @ExceptionHandler(BadRequestException.class)
  public ResponseEntity<ApiError> handleBadRequest(BadRequestException ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError(
        ex.getCode(),
        ex.getMessage(),
        null,
        Instant.now(),
        req.getRequestURI()
    ));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
    Map<String, Object> details = new HashMap<>();
    details.put("fields", ex.getBindingResult().getFieldErrors().stream()
        .map(this::fieldErrorToMap)
        .toList());

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError(
        "INVALID_INPUT",
        "Los datos proporcionados no son válidos",
        details,
        Instant.now(),
        req.getRequestURI()
    ));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handleGeneric(Exception ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiError(
        "INTERNAL_ERROR",
        "Error interno del servidor",
        null,
        Instant.now(),
        req.getRequestURI()
    ));
  }

  private Map<String, Object> fieldErrorToMap(FieldError fe) {
    Map<String, Object> m = new HashMap<>();
    m.put("field", fe.getField());
    m.put("message", fe.getDefaultMessage());
    return m;
  }
}
