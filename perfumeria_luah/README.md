# Perfumería Luah API

API REST profesional para la gestión de un inventario de perfumes. Este proyecto implementa una **Arquitectura en Capas (Layered Architecture)** robusta, priorizando el rendimiento con Caché, la seguridad con validaciones y la mantenibilidad con patrones de diseño modernos.

---

## Tecnologías

* **Java 21** & **Spring Boot 3**
* **PostgreSQL**: Base de datos relacional (Dockerizada en puerto 5433).
* **Redis**: Sistema de caché en memoria para alto rendimiento.
* **Spring Data JPA**: Abstracción de persistencia (Hibernate).
* **SpringDoc OpenAPI**: Documentación automática con Swagger UI.
* **Lombok**: Reducción de código repetitivo (boilerplate).
* **Docker**: Contenedorización de servicios.
* **Maven**: Gestión de dependencias.

---

## Arquitectura del Proyecto

El proyecto sigue una estructura de **Arquitectura en Capas**, separando claramente las responsabilidades:

1.  **Controller Layer** (`/controller`): Maneja las peticiones HTTP, validaciones (`@Valid`) y respuesta al cliente. Solo trabaja con **DTOs**.
2.  **Service Layer** (`/service`): Contiene la lógica de negocio, manejo de caché (`@Cacheable`, `@CachePut`) y conversión de datos (Mappers).
3.  **Repository Layer** (`/repository`): Interfaz con la base de datos usando Spring Data JPA.
4.  **Domain/Entity** (`/entity`): Representación de las tablas de la base de datos.

### Estructura de Carpetas
```text
src/main/java/com/perfumeria/perfumeria_luah
│
├── config/          # Configuraciones (Swagger, Redis, etc.)
├── controller/      # Endpoints REST y GlobalExceptionHandler
├── dto/             # Objetos de Transferencia de Datos (Request/Response)
├── entity/          # Entidades JPA (Base de datos)
├── exception/       # Excepciones personalizadas (Business Logic)
├── mapper/          # Conversor DTO <-> Entity
├── repository/      # Interfaces JpaRepository
└── service/         # Lógica de negocio y Caché