# Notes Manager (Full-stack Test Task)

Notes management application consisting of a Java (Spring Boot) backend and a React frontend. Includes CRUD operations, localization (UK/EN), and E2E testing.

## Tech Stack
* Backend: Java 17, Spring Boot, Spring Data JPA, PostgreSQL
* Frontend: React, Zustand, Axios, i18next
* Testing: Cypress
* DevOps: Docker (PostgreSQL)

---

## Installation and Setup

### 1. Database
PostgreSQL is configured to run in a Docker container.
1. Navigate to the backend directory (/notes).
2. Execute the following command:
   docker-compose up -d
Connection parameters: port 5433.

### 2. Backend (API)
1. Open the project in your IDE (e.g., IntelliJ IDEA).
2. Run the main class: NotesApplication.java.
3. API access point: http://localhost:8080/api/notes.

### 3. Frontend (Client)
1. Navigate to the /front-notes directory.
2. Install dependencies:
   npm install
3. Start the application:
   npm run dev
4. Client access point: http://localhost:5173.

---

## Testing

Backend and frontend services must be active to execute E2E tests.

1. Launch Cypress UI:
   npx cypress open
2. Run tests in headless mode:
   npx cypress run

---

## Localization
The system supports switching between Ukrainian and English languages. Default language is set to Ukrainian.

## API Endpoints
* GET /api/notes - Retrieve all notes.
* GET /api/notes/{id} - Retrieve a specific note by ID.
* POST /api/notes - Create a new note.
* PUT /api/notes/{id} - Update an existing note.
* DELETE /api/notes/{id} - Delete a note.