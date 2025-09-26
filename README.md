# API Catalog (Spring Boot 3 + Postgres)

Pequeña **API REST** en **Java 17 + Spring Boot 3** que gestiona un catálogo de items (CRUD completo).  
Incluye **paginación, validación y persistencia** con PostgreSQL mediante JPA/Hibernate.  

## Tecnologías
- Java 17
- Spring Boot 3 (Web, Data JPA, Validation)
- PostgreSQL 16 (Docker)
- Maven
- JUnit 5

## Endpoints
- `GET /api/items` → lista paginada de items  
- `POST /api/items` → crear item  
- `GET /api/items/{id}` → ver un item  
- `PUT /api/items/{id}` → actualizar item  
- `DELETE /api/items/{id}` → borrar item  

## Cómo probar
```bash
# 1) Levanta base de datos
docker compose up -d

# 2) Arranca API
./mvnw spring-boot:run

# 3) Crear item
curl -X POST http://localhost:8080/api/items \
 -H "Content-Type: application/json" \
 -d '{"name":"Camiseta","description":"Algodón","price":19.99}'

# 4) Listar items
curl http://localhost:8080/api/items
