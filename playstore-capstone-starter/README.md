# Play Store – Spring Boot Microservices (Starter Kit)

This is a runnable starter for your Capstone: Play Store (microservices, JWT, H2, Eureka, Config, Gateway, Feign, Swagger).  
Each microservice is an independent Maven project.

## Services
- `eureka-server` (8761)
- `config-server` (8888)
- `api-gateway` (8080)
- `owner-service` (8081)
- `user-service` (8082)
- `notification-service` (8083)
- `frontend` (static HTML on 5500 via `npx serve` or open in browser)

> Start order: **eureka-server → config-server → owner-service → user-service → notification-service → api-gateway**

### Quick Start (Java 17+, Maven)
In each service folder, run:
```bash
mvn spring-boot:run
```
Open Eureka: http://localhost:8761  
Gateway test: http://localhost:8080/actuator/health

### Default Users
- Owner: email `owner@example.com`, password `owner123`
- User:  email `user@example.com`,  password `user123`

### Notes
- JWT secret is hardcoded for demo (do **not** use in production).
- H2 console enabled at `/h2-console` in each service.
- Swagger UI per service at `/swagger-ui.html`.
- This is a **starter**: add more endpoints, DTOs, validations, tests, and production hardening as needed.
