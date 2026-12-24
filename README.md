# Carros Portfólio
Catálogo de marcas/modelos com país de origem e preço FIPE convertido para a moeda do país de origem e do país de preferência do usuário.

## Rodar
```bash
docker compose up --build
cd frontend && npm install && npm run dev
```
Backend: http://localhost:8080/api/brands · Front: http://localhost:5173

## Stack
Java 21, Spring Boot 3, PostgreSQL + Flyway, React + Vite, JUnit/Mockito.
Conversão cambial não é preço de mercado local.
