# Student Management System

A RESTful API for managing students built with Spring Boot, MySQL, and Flyway.

## Table of Contents

- [Features](#features)
- [Prerequisites](#prerequisites)
- [Technology Stack](#technology-stack)
- [Setup Instructions](#setup-instructions)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [API Endpoints](#api-endpoints)
- [cURL Examples](#curl-examples)
- [Database Setup](#database-setup)

## Features

- ✅ CRUD operations for students
- ✅ Input validation
- ✅ Database migrations with Flyway
- ✅ Swagger/OpenAPI documentation
- ✅ RESTful API design

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- MySQL database `student_db` created

## Technology Stack

- **Framework**: Spring Boot 4.0.0
- **Database**: MySQL
- **ORM**: Spring Data JPA / Hibernate
- **Migration Tool**: Flyway
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Build Tool**: Maven

## Setup Instructions

1. **Clone the repository** (if applicable)
   ```bash
   git clone <repository-url>
   cd system
   ```

2. **Configure Database**
   - Ensure MySQL is running
   - Create database: `student_db`
   - Update `application.properties` with your MySQL credentials if needed

3. **Build the project**
   ```bash
   ./mvnw clean install
   ```

## Running the Application

### Using Maven Wrapper
```bash
./mvnw spring-boot:run
```

### Using Maven (if installed)
```bash
mvn spring-boot:run
```

### Using JAR file
```bash
./mvnw clean package
java -jar target/system-0.0.1-SNAPSHOT.jar
```

The application will start on **http://localhost:8087**

## API Documentation

### Swagger UI

Once the application is running, access the interactive API documentation at:

**http://localhost:8087/swagger-ui.html**

Or the newer Swagger UI at:

**http://localhost:8087/swagger-ui/index.html**

### OpenAPI JSON

The OpenAPI specification is available at:

**http://localhost:8087/v3/api-docs**

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create a new student |
| PUT | `/api/students/{id}` | Update an existing student |
| DELETE | `/api/students/{id}` | Delete a student |

## cURL Examples

### 1. Get All Students

```bash
curl -X GET http://localhost:8087/api/students
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "KAJAL",
    "email": "kajal@gmail.com",
    "course": "Java",
    "age": 28
  },
  {
    "id": 2,
    "name": "ANA",
    "email": "ana@gmail.com",
    "course": "Spring Boot",
    "age": 25
  }
]
```

### 2. Get Student by ID

```bash
curl -X GET http://localhost:8087/api/students/1
```

**Response:**
```json
{
  "id": 1,
  "name": "KAJAL",
  "email": "kajal@gmail.com",
  "course": "Java",
  "age": 28
}
```

### 3. Create a New Student

```bash
curl -X POST http://localhost:8087/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "course": "Computer Science",
    "age": 22
  }'
```

**Response (201 Created):**
```json
{
  "id": 3,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "course": "Computer Science",
  "age": 22
}
```

### 4. Update an Existing Student

```bash
curl -X PUT http://localhost:8087/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "KAJAL Updated",
    "email": "kajal.updated@gmail.com",
    "course": "Advanced Java",
    "age": 29
  }'
```

**Response:**
```json
{
  "id": 1,
  "name": "KAJAL Updated",
  "email": "kajal.updated@gmail.com",
  "course": "Advanced Java",
  "age": 29
}
```

### 5. Delete a Student

```bash
curl -X DELETE http://localhost:8087/api/students/1
```

**Response:** `204 No Content`

### 6. Pretty Print JSON Responses

To format JSON responses for better readability:

```bash
curl -X GET http://localhost:8087/api/students | python3 -m json.tool
```

Or using `jq` (if installed):

```bash
curl -X GET http://localhost:8087/api/students | jq
```

## Student Entity Schema

```json
{
  "id": "integer (auto-generated)",
  "name": "string (required, not blank)",
  "email": "string (required, valid email format)",
  "course": "string (required, not blank)",
  "age": "integer (optional)"
}
```

## Validation Rules

- **name**: Required, cannot be blank
- **email**: Required, must be a valid email format
- **course**: Required, cannot be blank
- **age**: Optional integer

## Error Responses

### 400 Bad Request
Invalid input data (validation errors):
```json
{
  "timestamp": "2025-12-22T17:20:00.000Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/students"
}
```

### 404 Not Found
Student not found:
```json
{
  "timestamp": "2025-12-22T17:20:00.000Z",
  "status": 404,
  "error": "Not Found",
  "message": "Student not found",
  "path": "/api/students/999"
}
```

### 500 Internal Server Error
Server error:
```json
{
  "timestamp": "2025-12-22T17:20:00.000Z",
  "status": 500,
  "error": "Internal Server Error",
  "path": "/api/students"
}
```

## Database Setup

### Create Database

```sql
CREATE DATABASE student_db;
```

### Manual Migration (if Flyway doesn't run automatically)

If you need to manually run migrations:

```bash
# Using MySQL command line
mysql -u root -p student_db < src/main/resources/db/migration/V1__create_student_table.sql
mysql -u root -p student_db < src/main/resources/db/migration/V2__insert_initial_data.sql
```

### Database Configuration

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=your_password
```

## Testing with Postman

1. Import the API collection (if available)
2. Set base URL: `http://localhost:8087`
3. Use the endpoints listed above

## Testing with Swagger UI

1. Navigate to http://localhost:8087/swagger-ui/index.html
2. Explore available endpoints
3. Test endpoints directly from the browser
4. View request/response schemas

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/student/management/system/
│   │       ├── configuration/
│   │       │   ├── OpenApiConfig.java
│   │       │   └── SpringConfig.java
│   │       ├── controller/
│   │       │   └── StudentController.java
│   │       ├── entity/
│   │       │   └── Student.java
│   │       ├── repository/
│   │       │   └── StudentRepository.java
│   │       ├── service/
│   │       │   └── StudentService.java
│   │       └── SystemApplication.java
│   └── resources/
│       ├── application.properties
│       └── db/
│           └── migration/
│               ├── V1__create_student_table.sql
│               └── V2__insert_initial_data.sql
└── test/
```

## Troubleshooting

### Application won't start
- Check if MySQL is running: `lsof -i :3306`
- Verify database exists: `mysql -u root -p -e "SHOW DATABASES;"`
- Check application logs for errors

### Database connection errors
- Verify MySQL credentials in `application.properties`
- Ensure MySQL server is running
- Check if database `student_db` exists

### 500 Internal Server Error
- Check if database tables exist
- Verify Flyway migrations have run
- Check application logs for detailed error messages

### Swagger UI not accessible
- Ensure application is running on port 8087
- Try: http://localhost:8087/swagger-ui/index.html
- Check if SpringDoc dependency is properly added

## License

This project is licensed under the Apache License 2.0.

## Author

Student Management System

