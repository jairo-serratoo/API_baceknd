package com.example.productsapi.exception;

/**
 * Excepción para recursos no encontrados.
 */
public class NotFoundException extends RuntimeException {

  private final String code;

  /**
   * Crea una excepción de not found.
   *
   * @param code código de error
   * @param message mensaje
   */
  public NotFoundException(String code, String message) {
    super(message);
    this.code = code;
  }

  /**
   * @return código de error
   */
  public String getCode() {
    return code;
  }
}
