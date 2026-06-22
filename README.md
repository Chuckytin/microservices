# Microservices Project - Sistema de E-commerce

Proyecto de aprendizaje con microservicios en Spring Boot 4.0.6 y Java 21.

## Tecnologías

- Java 21
- Spring Boot 4.0.6
- Maven
- MySQL (Order e Inventory)
- MongoDB (Product)
- Resilience4j (Circuit Breaker + Retry)
- Keycloak (Autenticación)
- Flyway (Migraciones de base de datos)
- Docker

## Microservicios

| Servicio | Puerto | Base de datos |
|----------|--------|---------------|
| API Gateway | 8080 | - |
| Order Service | 8081 | MySQL |
| Inventory Service | 8082 | MySQL |
| Product Service | 8083 | MongoDB |

## Comunicación entre servicios

- Order Service → Inventory Service (verifica stock)
- Resilience4j con Circuit Breaker y Retry
- Fallback: devuelve false si Inventory no responde

## Requisitos

- Java 21
- Maven
- Docker (opcional)

## Configuración

1. Copiar `.env.example` a `.env` en cada servicio
2. Configurar variables de entorno

## Ejecución con Docker

Cada servicio tiene su propio docker-compose:

```bash
# Inventory Service
cd inventory-service
docker-compose up -d

# Order Service
cd order-service
docker-compose up -d

# Product Service
cd product-service
docker-compose up -d

# API Gateway (Keycloak)
cd api-gateway
docker-compose up -d
