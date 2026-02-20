# Task Manager Project (Beginner Friendly Guide)

This file explains the project like you are completely new to backend development.

GitHub repository: https://github.com/XenofonLogo/task-manager-spring-boot

## What is this project?

Think of this as a small app that keeps a to-do list, but on a server.

Instead of clicking buttons in a website UI, we send HTTP requests (for example from Postman, curl, or frontend code), and this backend stores and returns task data.

A task has:

- id (number, created automatically)
- title (required)
- description (optional)
- status (TODO, IN_PROGRESS, DONE)
- createdAt (date/time created automatically)

## What happens when you run it?

When the app starts:

1. Spring Boot starts a web server (usually on port 8080).
2. The project creates an in-memory H2 database.
3. API endpoints become available at paths like /tasks.

In-memory means data is temporary. If you stop the app, data is gone.

## What is Spring Boot doing here?

Spring Boot handles a lot for you:

- Creates HTTP server
- Maps URLs to Java methods
- Connects Java objects to database tables (JPA)
- Handles JSON request/response conversion

## How the code is organized

The project uses a layered structure to keep code clean:

- controller: receives HTTP requests and returns HTTP responses
- service: business rules and app logic
- repository: database access
- model: Java classes that represent data
- dto: API request/response classes (what clients send/receive)

### Why layers?

Because mixing everything in one file becomes messy quickly.

Layers make code easier to understand, test, and maintain.

## Request flow (simple)

Example: create a task

1. You send POST /tasks with JSON body
2. Controller receives DTO input (`TaskRequest`)
3. Service applies rules (for example default status TODO if missing)
4. Repository saves it in DB
5. Controller returns DTO output (`TaskResponse`) as JSON with 201 status

## Important business rules

- title must not be blank
- status becomes TODO if you do not send it
- if task id does not exist, API returns 404

## Error handling

There is a global exception handler.

This means errors are returned in a consistent JSON format (status, message, path, etc.) instead of random stack traces.

## How to run

From project root:

```bash
./mvnw spring-boot:run
```

Then open:

- API root: http://localhost:8080/
- Tasks endpoint: http://localhost:8080/tasks
- H2 console: http://localhost:8080/h2-console

## If port 8080 is busy

Run on another port:

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="--server.port=9090"
```

Then use http://localhost:9090

## How to test with curl

Create:

```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot","description":"Read docs"}'
```

Get all:

```bash
curl http://localhost:8080/tasks
```

Get one:

```bash
curl http://localhost:8080/tasks/1
```

Update:

```bash
curl -X PUT http://localhost:8080/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot Well","description":"Practice APIs","status":"DONE"}'
```

Delete:

```bash
curl -X DELETE http://localhost:8080/tasks/1
```

## How to read this project as a beginner

A good learning order:

1. TaskManagerApplication (entry point)
2. model/Task and model/TaskStatus
3. repository/TaskRepository
4. service/TaskService
5. controller/TaskController
6. controller/GlobalExceptionHandler

If you read in this order, everything will make more sense.

## What to build next (beginner roadmap)

When you feel ready, you can add:

- pagination and sorting for GET /tasks
- filtering by status
- authentication and authorization
- persistent DB (PostgreSQL/MySQL)
- Docker setup

That is the normal path from a simple project to a production-ready service.
