# Perfumería Luah API

Proyecto backend desarrollado con **Java 17** y **Spring Boot 3** siguiendo los principios de la **Arquitectura Hexagonal**.

## Tecnologías
- **Spring Boot 3**
- **Spring Data JPA** (PostgreSQL)
- **Spring Data Redis** (Caché de alto rendimiento)
- **SpringDoc OpenAPI** (Swagger UI)
- **Lombok** (Para reducir lineas de codigo)
- **Docker** (Infraestructura)

## Arquitectura
El proyecto está dividido en tres capas principales:
1. **Domain**: Lógica de negocio y modelos puros.
2. **Application**: Casos de uso y servicios.
3. **Infrastructure**: Adaptadores de entrada (REST Controllers) y salida (Persistencia).

## Instalación y Ejecución
1. Levantar la infraestructura con Docker:
   ```bash
   docker run --name postgres-luah -e POSTGRES_PASSWORD=secreto -e POSTGRES_DB=perfumeria_db -p 5433:5432 -d postgres
   docker run --name redis-luah -p 6379:6379 -d redis:alpine