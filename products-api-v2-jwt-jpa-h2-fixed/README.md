
# Products API (Enterprise Style Example)

API REST construida con **Spring Boot 3 + Java 21** para gestión de productos con **autenticación JWT**.

Este proyecto está diseñado como **referencia de buenas prácticas** para desarrollo de APIs empresariales:
- Arquitectura en capas
- Seguridad con JWT
- Persistencia con JPA
- Documentación clara
- Preparado para pruebas con Postman

---

# Arquitectura General

El sistema sigue una **arquitectura en capas (Layered Architecture)** ampliamente usada en sistemas empresariales.

```mermaid
flowchart TD
Client[Client / Postman / Frontend]
Client --> Controller

Controller[Controller Layer]
Controller --> Service

Service[Service Layer]
Service --> Repository

Repository[Repository Layer]
Repository --> DB[(Database H2)]
```

Capas principales:

| Capa | Responsabilidad |
|-----|----------------|
Controller | Exponer endpoints REST |
Service | Lógica de negocio |
Repository | Acceso a datos |
Model | Entidades persistentes |
Security | Configuración de autenticación y JWT |

---

# Flujo de Autenticación JWT

```mermaid
sequenceDiagram
participant Client
participant API
participant Security

Client->>API: POST /auth/login
API->>Security: Validar credenciales
Security-->>API: Generar JWT
API-->>Client: access_token

Client->>API: GET /products
Note right of Client: Authorization: Bearer token
API->>Security: Validar JWT
Security-->>API: Token válido
API-->>Client: Response
```

---

# Stack Tecnológico

| Tecnología | Uso |
|-----------|-----|
Java 21 | Lenguaje principal |
Spring Boot 3 | Framework backend |
Spring Security | Autenticación |
JWT | Autorización |
Spring Data JPA | Persistencia |
H2 Database | Base de datos en memoria |
Maven | Gestión de dependencias |
Postman | Pruebas del API |

---

# Estructura del Proyecto

```
src/main/java/com/example/productsapi

controller/
 ├─ AuthController
 └─ ProductController

service/
 └─ ProductService

service/impl/
 └─ ProductServiceImpl

repository/
 └─ ProductRepository

model/
 └─ Product

security/
 ├─ SecurityConfig
 └─ JwtService

ProductsApiApplication
```

---

# Seguridad

Todos los endpoints están protegidos por **Spring Security** excepto:

```
/auth/**
/h2-console/**
```

Endpoints protegidos requieren header:

```
Authorization: Bearer <JWT_TOKEN>
```

---

# Configuración JWT

Configuración ubicada en:

```
application.yml
```

Ejemplo:

```
app:
  jwt:
    secret: 0123456789abcdef0123456789abcdef
    issuer: products-api
    ttl-seconds: 28800
```

| Campo | Descripción |
|------|-------------|
secret | clave para firmar el token |
issuer | emisor del token |
ttl-seconds | duración del token |

---

# Endpoints

## Autenticación

### Login

```
POST /auth/login
```

Body:

```json
{
 "username": "admin",
 "password": "password123"
}
```

Response:

```json
{
 "access_token": "jwt-token",
 "token_type": "Bearer",
 "expires_in": 28800
}
```

---

# Products API

Todos requieren token JWT.

## List Products

```
GET /products
```

Parámetros opcionales:

```
page
limit
sort
order
category
minPrice
maxPrice
```

Ejemplo:

```
GET /products?page=1&limit=10&sort=createdAt&order=desc
```

---

## Get Product

```
GET /products/{id}
```

---

## Create Product

```
POST /products
```

Body:

```json
{
 "name": "Laptop",
 "description": "Laptop para desarrollo",
 "price": 1200,
 "category": "electronics",
 "stock": 10
}
```

---

## Update Product

```
PATCH /products/{id}
```

---

## Delete Product

```
DELETE /products/{id}
```

---

# Base de Datos

Se utiliza **H2 en memoria** para pruebas.

Configuración:

```
spring.datasource.url=jdbc:h2:mem:productsdb
```

Consola:

```
http://localhost:8080/v1/h2-console
```

---

# Datos de prueba

El proyecto incluye:

```
src/main/resources/data.sql
```

Este archivo inserta datos iniciales automáticamente.

---

# Cómo ejecutar el proyecto

## 1 Clonar

```
git clone <repo>
```

## 2 Compilar

```
mvn clean install
```

## 3 Ejecutar

```
mvn spring-boot:run
```

API disponible en:

```
http://localhost:8080/v1
```

---

# Pruebas con Postman

1. Importar colección

```
products-api-v2.postman_collection.json
```

2. Importar environment

```
products-api-v2.postman_environment.json
```

3. Ejecutar:

```
Auth → Login
```

El token se guarda automáticamente en el environment.

---

# Variables de Environment

```
baseUrl = http://localhost:8080/v1
token = (automático)
productId = 1
```

---

# Buenas prácticas aplicadas

✔ Arquitectura en capas  
✔ Interfaces para desacoplamiento  
✔ Seguridad JWT  
✔ Configuración externalizada  
✔ Persistencia con JPA  
✔ Datos de prueba automáticos  

---

# Posibles mejoras (Enterprise)

- Swagger / OpenAPI
- DTO + MapStruct
- Global Exception Handler
- Logging estructurado
- Testcontainers
- Observabilidad (Micrometer + Prometheus)
- Docker
- CI/CD Pipeline

---

# Autor

Proyecto de ejemplo para aprendizaje y pruebas de APIs empresariales con Spring Boot.
