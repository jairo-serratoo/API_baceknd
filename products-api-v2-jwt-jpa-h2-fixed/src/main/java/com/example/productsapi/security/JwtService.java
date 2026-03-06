package com.example.productsapi.security;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.SignedJWT;
import com.nimbusds.jwt.JWTClaimsSet;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;

/**
 * Servicio para emisión de JWT con HMAC HS256 (TEST).
 *
 * <p>Implementación simple usando Nimbus directamente, evitando clases de Spring como ImmutableSecret.</p>
 */
@Service
public class JwtService {

  private final String issuer;
  private final long ttlSeconds;
  private final byte[] secretBytes;

  /**
   * Crea el servicio de JWT.
   *
   * @param secret secreto HMAC (mínimo 32 caracteres recomendado)
   * @param issuer emisor
   * @param ttlSeconds tiempo de vida en segundos
   */
  public JwtService(@Value("${app.jwt.secret}") String secret,
                    @Value("${app.jwt.issuer}") String issuer,
                    @Value("${app.jwt.ttl-seconds}") long ttlSeconds) {
    this.issuer = issuer;
    this.ttlSeconds = ttlSeconds;
    this.secretBytes = secret.getBytes(StandardCharsets.UTF_8);
  }

  /**
   * @return TTL del token en segundos.
   */
  public long ttlSeconds() {
    return ttlSeconds;
  }

  /**
   * Emite un token JWT HS256.
   *
   * @param username usuario (subject)
   * @param role rol simple
   * @return JWT compacto
   */
  public String issueToken(String username, String role) {
    try {
      Instant now = Instant.now();
      Instant exp = now.plusSeconds(ttlSeconds);

      JWTClaimsSet claims = new JWTClaimsSet.Builder()
          .issuer(issuer)
          .issueTime(Date.from(now))
          .expirationTime(Date.from(exp))
          .subject(username)
          .claim("username", username)
          .claim("roles", List.of(role))
          .claim("userId", "123")
          .build();

      JWSHeader header = new JWSHeader(JWSAlgorithm.HS256);

      SignedJWT signedJWT = new SignedJWT(header, claims);
      JWSSigner signer = new MACSigner(secretBytes);
      signedJWT.sign(signer);

      return signedJWT.serialize();
    } catch (JOSEException e) {
      throw new IllegalStateException("No se pudo firmar el JWT", e);
    }
  }
}
