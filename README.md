# API Catalog (Spring Boot 3)

Pequeña API REST (CRUD de `Item`) con Spring Boot 3, JPA y Postgres.

## Ejecutar
1) Inicia Postgres con Docker:
```bash
docker compose up -d
```
2) Compila y ejecuta la app:
```bash
./mvnw spring-boot:run
```
Endpoints: `GET/POST /api/items`, `GET/PUT/DELETE /api/items/{id}`

## Empaquetar + Docker
```bash
mvn -DskipTests package
docker build -t api-catalog-spring:latest .
docker run -p 8080:8080 --env SPRING_PROFILES_ACTIVE=default api-catalog-spring:latest
```
