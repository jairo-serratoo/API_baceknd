package com.example.productsapi.exception;

/**
 * Excepción para solicitudes inválidas.
 */
public class BadRequestException extends RuntimeException {

  private final String code;

  /**
   * Crea una excepción de bad request.
   *
   * @param code código de error
   * @param message mensaje
   */
  public BadRequestException(String code, String message) {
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
