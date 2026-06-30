# User Service — Week 5 Microservices

STEM OPT Training Program | Hashclick Solutions | Java — Spring Boot Microservices

## Description
The User Service is a standalone microservice responsible for user registration, login, and JWT token validation. It runs independently on port 8081 and is called by the Task Service for authentication.

## Port
`8081`

## Technologies
- Java 17
- Spring Boot 3.2.5
- Spring Security + JWT (jjwt 0.11.5)
- Spring Data JPA
- H2 In-Memory Database
- Maven 3.9.16

## API Endpoints

| Method | URL | Description | Auth |
|--------|-----|-------------|------|
| POST | /api/users/register | Register new user | No |
| POST | /api/users/login | Login and get JWT | No |
| GET | /api/users/validate?token= | Validate JWT token | No |
| GET | /api/users | Get all users | JWT |
| GET | /api/users/{id} | Get user by ID | JWT |

## How to Run
```bash
cd user-service
mvn spring-boot:run
```

Service starts at: `http://localhost:8081`

## Related Service
- [Task Service](https://github.com/arungampala369-dotcom/hashclick-week5-task-service) — calls this service to validate tokens
