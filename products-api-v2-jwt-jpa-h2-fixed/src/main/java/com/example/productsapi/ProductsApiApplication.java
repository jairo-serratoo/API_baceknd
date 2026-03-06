package com.example.productsapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del API de Productos v2.
 */
@SpringBootApplication
public class ProductsApiApplication {

  /**
   * Método main.
   *
   * @param args argumentos de inicio
   */
  public static void main(String[] args) {
    SpringApplication.run(ProductsApiApplication.class, args);
  }
}
