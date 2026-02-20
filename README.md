# Task Manager REST API

A clean, portfolio-ready backend project built with Java 17 and Spring Boot 4.

GitHub repository: https://github.com/XenofonLogo/task-manager-spring-boot

This API manages tasks using a layered architecture (Controller, Service, Repository, Model), includes validation and centralized error handling, and runs with an H2 in-memory database for fast local development.

## Highlights

- Java 17 + Spring Boot 4 + Maven
- RESTful CRUD endpoints for tasks
- DTO-based API contracts (`TaskRequest`, `TaskResponse`)
- Business rules implemented cleanly:
  - title is required and must not be blank
  - status defaults to TODO when not provided
- Consistent error responses for 400 and 404 cases
- H2 console enabled for local inspection
- Integration tests for core API behavior

## Tech Stack

- Java 17
- Spring Boot 4
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Architecture

src/main/java/com/example/taskmanager

- controller: HTTP layer and exception handling
- service: business logic and transactions
- repository: data access with JPA
- model: entity and enum definitions
- dto: request/response objects used by the API
- TaskManagerApplication: application entry point

## Quick Start

### Prerequisites

- Java 17+
- Maven (or use the included Maven wrapper)

### Run

Using Maven wrapper:

```bash
./mvnw spring-boot:run
```

Using Maven:

```bash
mvn spring-boot:run
```

Default URL:

http://localhost:8080

If port 8080 is already in use:

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="--server.port=9090"
```

## API Endpoints

- GET /tasks → list all tasks
- GET /tasks/{id} → get one task
- POST /tasks → create task
- PUT /tasks/{id} → update task
- DELETE /tasks/{id} → delete task

## Request Examples

Create task:

```json
{
  "title": "Finish portfolio project",
  "description": "Implement endpoints and test with Postman",
  "status": "IN_PROGRESS"
}
```

Notes:
- `id` and `createdAt` are response fields (read-only)
- request body uses DTO validation (`title` must not be blank)

Create task without status (defaults to TODO):

```json
{
  "title": "Write README",
  "description": "Add setup and usage docs"
}
```

Update task:

```json
{
  "title": "Write professional README",
  "description": "Improve project documentation",
  "status": "DONE"
}
```

## Response Codes

- 200 OK → successful GET, PUT
- 201 Created → successful POST
- 204 No Content → successful DELETE
- 400 Bad Request → validation failure (for example: blank title)
- 404 Not Found → task ID not found

## H2 Console

- URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:taskdb
- Username: sa
- Password: (empty)

## Testing

Run tests with:

```bash
./mvnw test
```

## CV / Portfolio Summary

Developed a production-style Spring Boot REST API for task management using layered architecture, JPA persistence, validation, transaction boundaries, centralized exception handling, and integration testing. Demonstrates strong backend fundamentals and clean code structure suitable for junior-to-mid backend portfolio presentation.

## Beginner Guide

If you want a non-technical, beginner-friendly walkthrough of this project, read:

[README-BEGINNER.md](README-BEGINNER.md)
