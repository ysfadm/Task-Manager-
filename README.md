# Task Manager API

A simple Spring Boot To-Do backend. Provides basic CRUD endpoints with in-memory (volatile) storage.

## Requirements

- Java 21
- Maven 3.8+

## Running the Application

```bash
mvn spring-boot:run
```

## HTTP Endpoints

- `GET /tasks` — list all tasks
- `GET /tasks/{id}` — get a single task
- `POST /tasks` — create a new task
  - Example body:
  ```json
  { "title": "shopping", "description": "buy milk", "status": "PENDING" }
  ```
- `PUT /tasks/{id}` — update a task
- `DELETE /tasks/{id}` — delete a task

## Notes

- `status` field: `PENDING`, `IN_PROGRESS`, `DONE`
- Data is not persistent; it will be cleared when the application is restarted.
- Validation: `title` cannot be empty.
