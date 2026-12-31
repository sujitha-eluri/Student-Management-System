# Student Management System — Exercise 1

This project completes **Backend Hands-on Lab Exercise 1: Spring REST API Fundamentals**.

## Requirements covered
- Spring Boot application
- `Student` class with `studentId`, `studentName`, `department`, `email`, and `marks`
- `StudentController`
- CRUD REST endpoints:
  - `GET /students`
  - `GET /students/{id}`
  - `POST /students`
  - `PUT /students/{id}`
  - `DELETE /students/{id}`

## Technology
- Java 17
- Spring Boot 3.4.5
- Spring Web
- Maven

## Run the application
Make sure Java 17+ and Maven are installed. From this folder, run:

```bash
mvn spring-boot:run
```

The application starts at `http://localhost:8080`.

The current exercise stores records in memory, so data resets when the application restarts. MySQL and Spring Data JPA are part of the next lab exercise.

## Test the APIs

### 1. Get all students
`GET http://localhost:8080/students`

### 2. Get a student by ID
`GET http://localhost:8080/students/1`

### 3. Add a student
`POST http://localhost:8080/students`

Header: `Content-Type: application/json`

Body:
```json
{
  "studentName": "Rahul Kumar",
  "department": "Computer Science",
  "email": "rahul@example.com",
  "marks": 88.5
}
```

### 4. Update a student
`PUT http://localhost:8080/students/1`

Body:
```json
{
  "studentName": "Rahul Kumar",
  "department": "Information Technology",
  "email": "rahul.kumar@example.com",
  "marks": 90
}
```

### 5. Delete a student
`DELETE http://localhost:8080/students/1`

## Expected behavior
- `GET` returns `200 OK`.
- `POST` returns `201 Created` and the created student.
- `PUT` returns `200 OK` when the student exists.
- `DELETE` returns `204 No Content` when deletion succeeds.
- Requests for an unknown ID return `404 Not Found`.

## Suggested GitHub repository
`student-management-system`

Upload this project to your own GitHub account and submit your repository URL to your faculty. Do not upload generated `target/` files.
