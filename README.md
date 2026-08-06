# Task Manager REST API

A simple Task Manager REST API built with Spring Boot that performs CRUD (Create, Read, Update, Delete) operations on tasks.

## Features

- Create a task
- Retrieve all tasks
- Retrieve a task by ID
- Update a task
- Delete a task
- Interactive API testing using Swagger UI

## Tech Stack

Java 21
Spring Boot
Spring Data JPA
PostgreSQL
Maven
Swagger / OpenAPI

## Data Storage

This project uses PostgreSQL as the database and Spring Data JPA for data persistence. Tasks are stored permanently in the database.

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tasks` | Create a new task |
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks/{id}` | Retrieve a task by ID |
| PUT | `/api/tasks/{id}` | Update an existing task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Running the Application
1. Clone the repository.
2. Create a PostgreSQL database.
3. Update the database configuration in application.properties.
4. Run TaskmanagerApplication.
5. Access Swagger UI at:
   http://localhost:8080/swagger-ui/index.html
http://localhost:8080/swagger-ui/index.html
```

## Assignment
This project was initially developed as part of a backend internship assignment using in-memory storage. It was later enhanced with PostgreSQL and Spring Data JPA to persist task data in a relational database.
