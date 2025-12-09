# Task Management System - Backend

## Technology Stack
- Java 17+
- Spring Boot 3.2.0
- Spring Data MongoDB
- Spring Security with JWT
- Lombok
- Maven
- Springdoc OpenAPI (Swagger)

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- MongoDB (local installation or MongoDB Atlas)

## Setup Instructions

### 1. Install MongoDB
- Download and install MongoDB from https://www.mongodb.com/try/download/community
- Or use MongoDB Atlas (cloud)

### 2. Configure MongoDB
- Update `src/main/resources/application.properties` with your MongoDB connection string:
  ```
  spring.data.mongodb.uri=mongodb://localhost:27017/taskit
  ```

### 3. Build and Run
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. API Documentation
Once the application is running, access Swagger UI at:
- http://localhost:8080/swagger-ui.html

### 5. Test Endpoints
- Register: POST http://localhost:8080/api/auth/register
- Login: POST http://localhost:8080/api/auth/login

## Project Structure
```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/taskit/
│   │   │   ├── config/          # Configuration classes
│   │   │   ├── controller/      # REST controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── entity/          # MongoDB entities
│   │   │   ├── repository/      # MongoDB repositories
│   │   │   ├── security/        # Security configuration
│   │   │   ├── service/         # Business logic
│   │   │   └── util/            # Utility classes
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Default Configuration
- Server Port: 8080
- JWT Expiration: 24 hours
- Max File Upload: 5MB
- CORS: Enabled for localhost:3000 and localhost:5173

