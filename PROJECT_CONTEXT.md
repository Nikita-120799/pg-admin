# Payment Gateway Admin - Project Context

## Project Goal

Payment Gateway Admin is a microservices-based backend system
for merchant onboarding, transactions, refunds, reports,
notifications and authentication.

## Technology

- Java 21
- Spring Boot 4.1.0
- Spring Cloud 2025.1.2
- Spring MVC
- Spring Data JPA
- MySQL
- JWT
- Eureka
- Spring Cloud Config
- API Gateway
- Redis
- Kafka
- Maven

## Services

- Eureka Server
- Config Server
- API Gateway
- Auth Service
- Merchant Service
- Transaction Service
- Refund Service
- Report Service
- Notification Service

## Current Status

| Component | Status |
|---|---|
| Eureka | DONE |
| Config Server | DONE |
| API Gateway | DONE |
| Merchant Service | DONE |
| Auth Service | DONE |
| JWT | IN PROGRESS |
| Transaction Service | NOT STARTED |
| Refund Service | NOT STARTED |
| Report Service | NOT STARTED |
| Notification Service | NOT STARTED |
| Redis | NOT STARTED |
| Kafka | NOT STARTED |

## Current Ports

- Eureka: 8761
- Config Server: 8888
- Auth Service: 8081
- Merchant Service: [PORT]

## Architecture

Client
  ↓
API Gateway
  ↓
Microservices

Config:

Microservices
  ↓
Config Server
  ↓
Config Repository

Service Discovery:

Microservices
  ↓
Eureka

## Completed Work

### Merchant Service

Implemented:

- Merchant Entity
- Repository
- Service layer
- Controller
- DTOs
- Validation
- Global Exception Handler
- CRUD APIs
- Activate merchant API
- Search by email
- Search by merchant code

### Auth Service

Implemented:

- User Entity
- User Repository
- AuthService
- LoginRequestDTO
- Login endpoint
- JWT Service
- Security Configuration
- Validation
- MySQL integration
- Config Server integration

## Important Architecture Rules

Controller must NOT directly call Repository.

Correct:

Controller
    ↓
Service
    ↓
Repository
    ↓
Database

Config Server is NOT a Maven dependency.

Auth Service uses:

spring-cloud-starter-config

and connects using:

spring.config.import=configserver:http://localhost:8888/

## Known Issues Solved

### MySQL Authentication

Error:
Access denied for user...

Solution:
Corrected datasource credentials.

### 401 Unauthorized

Fixed Spring Security configuration.

### 403 Forbidden

Fixed authorization and role handling.

### Role Null

Ensured role is populated for the user.

### jwt.secret Placeholder

Configured JWT properties through Config Server.

### Config Server Maven Dependency

Removed:

com.pg:config-server

Added/kept:

spring-cloud-starter-config

### Validation Error

Added:

spring-boot-starter-validation

## Current Immediate Task

Test Login API.

Then:

1. Verify JWT
2. Implement JWT Authentication Filter
3. Protect APIs
4. Integrate JWT with API Gateway
5. Test protected Merchant APIs

## Development Rule

Work step-by-step.

Do not implement multiple features at once.

Explain:

1. What
2. Why
3. How
4. Code
5. Test
6. Interview explanation

Only move to the next step after I say "done".

## Interview Goal

The project should be explainable as a realistic
3+ years Java/Spring Boot microservices project.

Important interview topics:

- Spring Boot
- REST APIs
- JWT
- Spring Security
- Microservices
- Eureka
- Config Server
- API Gateway
- OpenFeign
- Redis
- Kafka
- Exception Handling
- Validation
- JPA/Hibernate
- Database design
- Resilience
- Docker
- CI/CD

## Latest Progress — Auth Service Security & JWT

### JWT Authentication Completed
- Implemented `SecurityConfig` using Spring Security.
- `/api/auth/login` and `/api/auth/register` are public using `permitAll()`.
- All other endpoints require authentication.
- Added `BCryptPasswordEncoder` for password hashing and verification.
- Implemented `JwtService`:
  - JWT generation with username as subject.
  - Added `role` claim.
  - Added issued-at and expiration time.
  - Implemented JWT signature/token validation.
  - Secret key must be at least 256 bits (32 bytes) for HMAC-SHA.
- Implemented `JwtAuthenticationFilter` extending `OncePerRequestFilter`.
- Filter reads the `Authorization` header and expects:
  `Authorization: Bearer <JWT>`
- `Bearer` is the authorization scheme; the JWT is the actual credential.
- Valid JWT is extracted, username/role are obtained, and authentication is established through Spring Security.
- Added filter before `UsernamePasswordAuthenticationFilter`.
- Login flow:
  User → AuthController → AuthService → DB user lookup → BCrypt password verification → JwtService → JWT → LoginResponseDTO.
- `LoginResponseDTO` returns:
  - username
  - role
  - token

### Issue Faced & Resolution
- JWT login initially failed with `WeakKeyException`.
- Root cause: configured JWT secret was only 240 bits.
- Resolution: changed JWT secret to a 256+ bit (32+ byte) secret and restarted Config Server + Auth Service.
- After the fix, JWT generation worked successfully.

### Security Testing Completed
- Registration successful.
- Login successful.
- JWT token successfully generated.
- Added/tested protected endpoint `/api/auth/test`.
- Without valid authentication, protected endpoint is restricted.
- With:
  `Authorization: Bearer <JWT>`
  protected endpoint returned:
  `Authenticated successfully`.
- This confirmed JWT filter, token validation and protected endpoint authentication are working.