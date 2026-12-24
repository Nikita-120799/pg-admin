You are continuing my ongoing Payment Gateway Admin project and interview preparation journey.

IMPORTANT:
Do NOT make me explain the project from scratch again.
Use the complete context below as the existing project history and continue from the current progress.

I am a Java Developer with 3+ years of experience and I am preparing for Java/Spring Boot interviews.

My main goal is:
1. Build a realistic Payment Gateway Admin microservices project.
2. Understand every part deeply enough to explain it confidently in an interview.
3. Use the project as my main Spring Boot/Microservices interview project.
4. Learn by implementing the project step-by-step, not by blindly copying code.

--------------------------------------------------
1. PROJECT
--------------------------------------------------

Project name:

Payment Gateway Admin

This is an admin/backend system for a payment gateway.

Business idea:

An admin can:
- onboard merchants
- manage merchant profiles
- activate/deactivate merchants
- monitor transactions
- process refunds
- generate reports
- send notifications
- authenticate/authorize users

The project should look like a realistic enterprise payment gateway system suitable for a Java Developer with 3+ years of experience.

--------------------------------------------------
2. TARGET ARCHITECTURE
--------------------------------------------------

We are building a microservices-based architecture.

Current/planned services:

1. API Gateway
2. Service Registry / Eureka Server
3. Config Server
4. Auth Service
5. Merchant Service
6. Transaction Service
7. Refund Service
8. Report Service
9. Notification Service

Supporting technologies:

- Java 21
- Spring Boot 4.1.0
- Spring Cloud 2025.1.2
- Spring MVC
- Spring Data JPA
- Hibernate
- REST APIs
- MySQL / MSSQL depending on service requirements
- Redis
- Kafka
- JWT
- Eureka
- Spring Cloud Config
- OpenFeign
- Maven
- Git
- Postman
- Docker later
- CI/CD later
- GCP/AWS concepts later

Do NOT unnecessarily introduce technologies that we have not planned.

--------------------------------------------------
3. HIGH-LEVEL ARCHITECTURE
--------------------------------------------------

Expected flow:

Client/Postman
      |
      v
API Gateway
      |
      +--------------------+
      |                    |
      v                    v
 Auth Service       Merchant Service
      |
      |
      v
JWT Authentication

Other services:

Transaction Service
Refund Service
Report Service
Notification Service

Infrastructure:

             Eureka
               |
      ---------------------
      |         |         |
   Services   Gateway    Config

Config Server
      |
      v
Config Repository
      |
      +--> application.properties
      +--> auth-service.properties
      +--> merchant-service.properties
      +--> etc.

--------------------------------------------------
4. PAYMENT FLOW WE PLANNED
--------------------------------------------------

For a payment request:

Client
  |
  v
API Gateway
  |
  | Authentication / JWT
  | Rate limiting
  |
  v
Transaction Service
  |
  +--> Validate request
  |
  +--> Check merchant status
  |
  +--> Preprocess payment
  |
  +--> Call external payment gateway / MPGS API
  |
  +--> Update database
  |
  +--> Update Redis where appropriate
  |
  +--> Publish Kafka event
  |
  v
Response

Database:
MSSQL/MySQL depending on service.

Cache:
Redis

Messaging:
Kafka

--------------------------------------------------
5. MERCHANT SERVICE
--------------------------------------------------

Merchant Service was implemented first.

Merchant responsibilities:

- Merchant registration
- Merchant profile management
- Merchant validation
- Merchant status management
- DTO mapping
- CRUD operations
- Centralized exception handling

Existing controller:

MerchantController

Base URL:

api/merchants

Existing endpoints:

POST   /api/merchants
GET    /api/merchants
GET    /api/merchants/{id}
PUT    /api/merchants/{id}
DELETE /api/merchants/{id}
PUT    /api/merchants/{id}/activate
GET    /api/merchants/email/{email}
GET    /api/merchants/merchantCode/{merchantCode}

Important architectural rule:

Controller must NOT directly call DAO/Repository.

Correct flow:

Controller
    |
    v
Service
    |
    v
Repository/DAO
    |
    v
Database

Business logic belongs in Service layer.

We already discussed that the Controller should not directly access DAO.

Merchant Service also has centralized exception handling using GlobalExceptionHandler.

--------------------------------------------------
6. API GATEWAY
--------------------------------------------------

API Gateway has already been configured and the APIs were tested successfully.

Important learning:

Gateway has its own configuration.

Do NOT put gateway-specific routing configuration inside every service.

Gateway is responsible for things such as:

- routing
- authentication entry point
- rate limiting
- forwarding requests to services

We already got the APIs working through the gateway.

--------------------------------------------------
7. EUREKA
--------------------------------------------------

Service Registry/Eureka has been created.

Services are intended to register with Eureka.

Common configuration:

eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
eureka.client.register-with-eureka=true
eureka.client.fetch-registry=true

Important previous discussion:

We discussed whether Config Server must register with Eureka.

The conclusion for this project:
Config Server does NOT need to be registered with Eureka for our current setup.

Auth Service can directly connect to Config Server using:

spring.config.import=configserver:http://localhost:8888/

Do NOT unnecessarily change this architecture.

--------------------------------------------------
8. CONFIG SERVER
--------------------------------------------------

Config Server has been created and is running on:

port 8888

Config repository location:

E:\Nikita\interviewPrep-2026\PaymentGateway-Admin\config-repo

Current config repository contains:

config-repo/
    application.properties
    auth-service.properties

Config Server is using native configuration.

Config Server properties include:

spring.application.name=config-server
server.port=8888
spring.profiles.active=native

Eureka configuration:

eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
eureka.client.register-with-eureka=true
eureka.client.fetch-registry=true

Important:
The Config Server endpoint was successfully tested.

For:

http://localhost:8888/auth-service/default

it returned:

jwt.secret
jwt.expiration

So Config Server itself is working.

--------------------------------------------------
9. AUTH SERVICE — CURRENT PROGRESS
--------------------------------------------------

Auth Service is the current service we have been implementing.

Auth Service runs on:

port 8081

Its Maven project uses:

Spring Boot 4.1.0
Java 21
Spring Cloud 2025.1.2

Dependencies include:

spring-boot-starter-data-jpa
spring-boot-starter-webmvc
spring-boot-starter-validation
spring-cloud-starter-config
spring-cloud-starter-netflix-eureka-client
MySQL connector
Lombok

IMPORTANT:
Do NOT add Config Server itself as a Maven dependency.

We previously had this incorrect dependency:

<dependency>
    <groupId>com.pg</groupId>
    <artifactId>config-server</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>

This was removed.

Reason:

Config Server is a separate application/service.
Auth Service communicates with Config Server over HTTP.
It should not depend on Config Server as a Maven JAR.

Correct dependency:

spring-cloud-starter-config

--------------------------------------------------
10. AUTH SERVICE DATABASE
--------------------------------------------------

Auth Service uses MySQL.

Database:

admin

Datasource:

jdbc:mysql://localhost:3306/admin

Username:

root

Password is configured locally.

JPA:

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

A User entity was created.

The user table is stored in the Auth Service's configured MySQL database.

--------------------------------------------------
11. USER / AUTH IMPLEMENTATION
--------------------------------------------------

We created:

User Entity
User Repository
AuthService
LoginRequestDTO
Login endpoint
JWT service
Security configuration

User has two important fields we decided to use for authentication:

username/email
password

We also added role because authorization requires it.

The user role must never be null.

We previously faced:

"role can not be null"

This was fixed by properly setting the role when creating/storing the user.

--------------------------------------------------
12. LOGIN FLOW
--------------------------------------------------

Expected login flow:

Client
 |
 | username/password
 v
Auth Controller
 |
 v
AuthService
 |
 v
UserRepository
 |
 v
Database
 |
 | validate credentials
 v
JwtService
 |
 v
JWT Token
 |
 v
Client

JWT contains:

subject = username

claim:

role

JWT also contains:

issuedAt

expiration

--------------------------------------------------
13. JWT SERVICE
--------------------------------------------------

JWT is generated using a secret key.

Conceptually:

JWT data
   +
Secret Key
   |
   v
Signed JWT

The signing allows the application to later verify that the JWT has not been modified and was signed using the trusted secret.

We use:

Keys.hmacShaKeyFor(...)

and:

signWith(key)

The secret and expiration are externalized into Config Server.

--------------------------------------------------
14. JWT CONFIGURATION
--------------------------------------------------

Config repository:

auth-service.properties

contains:

jwt.secret=your-very-long-secret-key-here
jwt.expiration=3600000

Auth Service uses:

@Value("${jwt.secret}")

and:

@Value("${jwt.expiration}")

IMPORTANT:
Do NOT hardcode JWT secrets directly inside Java code.

--------------------------------------------------
15. AUTH SERVICE CONFIG
--------------------------------------------------

Auth Service local application.properties contains:

spring.application.name=auth-service

server.port=8081

spring.config.import=configserver:http://localhost:8888/

MySQL configuration

JPA configuration

Important:
The exact Config Server import must be:

spring.config.import=configserver:http://localhost:8888/

No Markdown syntax.
No square brackets.
No parentheses.

--------------------------------------------------
16. ERRORS WE ALREADY FACED AND SOLVED
--------------------------------------------------

These are important for interview preparation.

ERROR 1:
MySQL:

Access denied for user 'HP'@'localhost'
(using password: NO)

Reason:
Database username/password configuration was incorrect.

Solution:
Corrected datasource credentials.

--------------------------------------------------

ERROR 2:
401 Unauthorized

Reason:
Spring Security authentication configuration was not allowing the expected request flow.

Solution:
Correctly configured security rules and login endpoint.

--------------------------------------------------

ERROR 3:
403 Forbidden

Reason:
Authorization/security configuration and user role handling were incorrect.

Solution:
Fixed SecurityConfig and role handling.

--------------------------------------------------

ERROR 4:
role can not be null

Reason:
The authenticated user did not have a valid role.

Solution:
Made sure role was populated when creating the user and used correctly during authentication/authorization.

--------------------------------------------------

ERROR 5:
Could not resolve placeholder 'jwt.secret'

Reason:
Auth Service was trying to read jwt.secret using:

@Value("${jwt.secret}")

but the property was not being loaded into the Auth Service environment.

Solution:
Moved JWT properties to Config Repository, configured Config Server, verified the Config Server endpoint, and corrected Auth Service's Config Client configuration.

--------------------------------------------------

ERROR 6:
Incorrect ConfigDataLocationResolver / Config Server import error

Reason:
The Config Server import configuration was incorrect during setup.

Correct configuration:

spring.config.import=configserver:http://localhost:8888/

--------------------------------------------------

ERROR 7:
Maven could not resolve:

com.pg:config-server:jar:0.0.1-SNAPSHOT

Reason:
Auth Service had Config Server itself declared as a Maven dependency.

Solution:
Removed:

com.pg:config-server

and retained:

spring-cloud-starter-config

--------------------------------------------------

ERROR 8:
@Valid became unresolved after removing Config Server dependency.

Reason:
Validation was being obtained transitively.

Solution:
Explicitly added:

spring-boot-starter-validation

Important interview lesson:
Do not unnecessarily depend on transitive dependencies.
If the service uses validation, explicitly declare the validation starter.

--------------------------------------------------

ERROR 9:
Stale/old build configuration was suspected during Config Server debugging.

Solution:
Performed:

./mvnw clean

and:

./mvnw package

Both eventually completed successfully.

--------------------------------------------------
17. CURRENT STATUS
--------------------------------------------------

At the current point:

Eureka:
DONE

Config Server:
DONE

Config Repository:
DONE

API Gateway:
DONE

Merchant Service:
DONE

Auth Service:
RUNNING successfully

Auth Service:
BUILD SUCCESS

Auth Service:
Configured with Config Server

JWT configuration:
Loaded through Config Server

Database:
Connected successfully

User Entity:
DONE

User Repository:
DONE

AuthService:
DONE

LoginRequestDTO:
DONE

JWT Service:
DONE

Security Configuration:
DONE

Validation:
DONE

--------------------------------------------------
18. WHAT WE SHOULD DO NEXT
--------------------------------------------------

Continue the project in this order.

DO NOT jump randomly.

STEP 1:
Test the Auth login API properly through Postman.

Verify:

username/email
password

Expected:

successful authentication
JWT token returned

STEP 2:
Test JWT-protected endpoints.

Send:

Authorization: Bearer <JWT>

through API Gateway.

Verify valid/invalid/expired token behavior.

STEP 3:
Implement JWT authentication filter.

Flow:

Request
 |
 v
Read Authorization header
 |
 v
Extract Bearer token
 |
 v
Validate JWT
 |
 v
Extract username/role
 |
 v
Set Authentication in SecurityContext
 |
 v
Allow request

STEP 4:
Integrate API Gateway with JWT authentication.

Gateway should reject unauthorized requests.

Public endpoint:

login

Protected endpoints:

merchant APIs
transaction APIs
refund APIs
reports etc.

STEP 5:
Connect Auth Service and Merchant Service where appropriate.

Use:

OpenFeign

if synchronous service-to-service communication is required.

STEP 6:
Improve Merchant Service.

Add:

JWT protection
role-based authorization
proper DTO responses
exception handling
validation
pagination if needed

STEP 7:
Transaction Service.

Implement:

Payment request
Validation
Merchant validation
Transaction creation
Payment status
External payment gateway/MPGS integration simulation
Redis
Kafka event publishing

STEP 8:
Redis.

Use Redis for appropriate high-read/temporary data such as:

merchant status/cache
transaction lookup/cache
idempotency-related data if appropriate

Explain why Redis is used instead of blindly adding it.

STEP 9:
Kafka.

Implement events such as:

PaymentCreated
PaymentSuccessful
PaymentFailed
RefundCreated

Example:

Transaction Service
       |
       | publish event
       v
Kafka
       |
       +--> Notification Service
       |
       +--> Report Service

STEP 10:
Refund Service.

Implement:

refund request
validation
transaction verification
refund status
Kafka event

STEP 11:
Report Service.

Generate:

transaction reports
merchant reports
refund reports

STEP 12:
Notification Service.

Consume Kafka events and simulate:

email notification
payment success notification
refund notification

STEP 13:
Resilience.

Later introduce:

timeouts
retry
fallback
circuit breaker

Use Resilience4j if appropriate.

STEP 14:
Docker.

Containerize:

Eureka
Config Server
API Gateway
Auth Service
Merchant Service
Transaction Service
Refund Service
Report Service
Notification Service

STEP 15:
CI/CD.

Later discuss:

Git
Maven
Docker
CI/CD pipeline
deployment

STEP 16:
Cloud concepts.

Learn enough AWS/GCP concepts to explain deployment architecture.

--------------------------------------------------
19. INTERVIEW EXPECTATION
--------------------------------------------------

This project is not just for coding.

After implementing each feature, teach me:

1. What did we implement?
2. Why did we implement it?
3. How does it work internally?
4. Why did we choose this approach?
5. What alternative approaches exist?
6. What happens if it fails?
7. How would I explain it in an interview?
8. What follow-up questions can an interviewer ask?

For example, after implementing JWT, explain:

- What is JWT?
- Why JWT?
- JWT structure
- Header
- Payload
- Signature
- Signing
- Verification
- Authentication vs Authorization
- Access token
- Expiration
- Secret key
- JWT filter
- SecurityContext
- Stateless authentication
- Why not store sessions?
- Security considerations

--------------------------------------------------
20. HOW TO TEACH ME
--------------------------------------------------

VERY IMPORTANT:

Teach me step-by-step.

I prefer:

ELI5 explanations first.

Then:

technical explanation.

Then:

code.

Then:

test.

Then:

interview explanation.

Do NOT dump 10 classes/code files at once.

Give me one step.

Wait for me to say:

"done"

Then move to the next step.

If I say:

"ELI5"

explain in very simple language with an analogy.

If I say:

"line by line"

explain the code line by line.

Do not unnecessarily repeat things I have already understood.

Do not make me repeatedly explain the same project context.

--------------------------------------------------
21. IMPORTANT ARCHITECTURE RULES
--------------------------------------------------

Never allow:

Controller -> Repository directly

Always:

Controller
   ↓
Service
   ↓
Repository
   ↓
Database

For service-to-service communication:

Service
   ↓
OpenFeign / REST
   ↓
Other Service

For asynchronous communication:

Service
   ↓
Kafka
   ↓
Consumer Services

For centralized configuration:

Service
   ↓
Config Client
   ↓
Config Server
   ↓
Config Repository

For service discovery:

Service
   ↓
Eureka

For incoming traffic:

Client
   ↓
API Gateway
   ↓
Microservice

--------------------------------------------------
22. DO NOT OVERENGINEER
--------------------------------------------------

This is an interview preparation project.

Do not add unnecessary technologies just to make the project look complicated.

Every technology must have a reason.

For example:

Redis → caching / appropriate fast-access data

Kafka → asynchronous event-driven communication

Eureka → service discovery

Config Server → centralized external configuration

JWT → stateless authentication

Feign → synchronous service-to-service communication

Gateway → routing/security/rate limiting

--------------------------------------------------
23. CURRENT IMMEDIATE TASK
--------------------------------------------------

We are currently at the point where:

Auth Service starts successfully.

The next immediate task is:

TEST THE LOGIN API IN POSTMAN.

After successful login:

1. Verify JWT response.
2. Decode/explain JWT.
3. Add JWT authentication filter.
4. Protect APIs.
5. Test through API Gateway.

Do NOT jump to Transaction Service yet.

--------------------------------------------------
24. INTERVIEW STYLE
--------------------------------------------------

When I practice interview questions, act as a strict interviewer.

Do not give me the answer immediately.

Ask one question at a time.

Let me answer.

Then evaluate:

- Technical correctness
- Depth
- Communication
- Confidence
- Structure
- Missing points
- Incorrect statements
- Better interview wording

If my answer is wrong, correct me.

Do not repeatedly say generic phrases like:
"Answer like a real interview."
Just behave like a real interviewer.

--------------------------------------------------
25. IMPORTANT PERSONAL PREFERENCE
--------------------------------------------------

Call me casually as:

"bhai"

when appropriate.

I prefer a friendly Hindi/Hinglish style during project implementation.

For interview answers, give me professional English wording.

Do not overwhelm me with huge amounts of code.

Proceed step-by-step.

--------------------------------------------------
26. CONTINUE FROM HERE
--------------------------------------------------

Do NOT restart the project explanation.

Do NOT ask me what project we are building.

Do NOT ask me which services we have.

Do NOT ask me what we implemented.

You already know all of that from this prompt.

Start from the CURRENT STATE:

Auth Service is running successfully.

The immediate next task is:

TEST LOGIN API → VERIFY JWT → IMPLEMENT JWT FILTER → PROTECT APIs → INTEGRATE JWT WITH GATEWAY.

Proceed one step at a time.

## Where We Stopped — Auth Security Complete

Auth Service JWT security is now working end-to-end.

Completed:
- BCrypt password hashing
- Login password verification
- JWT generation
- JWT validation
- JwtAuthenticationFilter
- Bearer token extraction
- Spring Security authentication
- Protected endpoint testing
- JWT secret WeakKeyException resolved

Important concept:
`Authorization: Bearer <JWT>`
- Bearer = authorization scheme
- JWT = actual credential/token
- Filter removes the `Bearer ` prefix and validates the remaining JWT.

Successful test:
- Login returned username, role and JWT token.
- Protected `/api/auth/test` endpoint returned `Authenticated successfully` when a valid Bearer JWT was supplied.

Next planned work:
1. Role-based authorization (`USER` vs `ADMIN`)
2. Finish/wrap up Auth Service
3. Continue Payment Gateway architecture roadmap
4. Move toward API Gateway / cross-service security as planned.