# Day 02 – Spring Data JPA and MySQL Connectivity

This folder contains the second backend lab for the Student Management System.

## Lab requirements covered
1. Connect Spring Boot with MySQL.
2. Use database `studentdb`.
3. Create a JPA `Student` entity.
4. Create `StudentRepository` extending `JpaRepository<Student, Long>`.
5. Implement `save()`, `findAll()`, `findById()` and `deleteById()` through the repository.

## Technology
- Java 17+
- Spring Boot 3.4.5
- Spring Data JPA / Hibernate
- MySQL
- Maven

## MySQL setup
Run the script in `database/studentdb.sql` in MySQL Workbench or the MySQL command line.

Set your local database credentials before running the app. The defaults are:
- Username: `root`
- Password: `change_me`

Do not commit your real database password to GitHub. You can set environment variables instead:
- Windows CMD: `set DB_USERNAME=root` and `set DB_PASSWORD=your_password`
- PowerShell: `$env:DB_USERNAME="root"` and `$env:DB_PASSWORD="your_password"`

Update `spring.datasource.username` and `spring.datasource.password` only if you prefer local-only configuration; never upload real credentials.

## Run
From this folder:

```bash
mvn spring-boot:run
```

The application uses port `8081` so it can coexist with the Day 01 project if both are running.

## REST API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/students` | Save a student |
| GET | `/students` | Fetch all students |
| GET | `/students/{id}` | Fetch one student |
| PUT | `/students/{id}` | Update a student |
| DELETE | `/students/{id}` | Delete a student |

Example POST JSON:

```json
{
  "studentName": "Rahul Kumar",
  "department": "Computer Science",
  "email": "rahul@example.com",
  "marks": 88.5
}
```

## Notes
- This exercise uses a real MySQL database, unlike Day 01's in-memory storage.
- Hibernate creates or updates the `students` table automatically.
- Do not upload `target/`, `.class` files, or real database credentials.
