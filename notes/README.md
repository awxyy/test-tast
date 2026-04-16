# Notes API Service

This is a RESTful API service for managing notes built with Java and Spring Boot. It uses PostgreSQL running in Docker and Flyway for database migrations.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Flyway
- PostgreSQL (Docker)
- Gradle

## Prerequisites

- Docker & Docker Compose: https://www.docker.com/get-started
- Java 17+: https://adoptium.net/

## How to Run

### 1. Start database

Run:

docker-compose up -d

This will start PostgreSQL on port 5433.

### 2. Run application

Windows:
gradlew.bat bootRun

Linux / macOS:
./gradlew bootRun

Flyway will automatically create tables and seed data.

## API URL

http://localhost:8080

CORS enabled for:
http://localhost:5173

## Endpoints

| Method | Endpoint         | Description          |
|--------|-----------------|----------------------|
| GET    | /api/notes      | Get all notes        |
| GET    | /api/notes/{id} | Get note by id       |
| POST   | /api/notes      | Create note          |
| PUT    | /api/notes/{id} | Update note          |
| DELETE | /api/notes/{id} | Delete note          |

## Example

curl -X GET http://localhost:8080/api/notes

## Stop database

docker-compose down