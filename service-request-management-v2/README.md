# Service Request Management Backend v2

Cleaned-up Spring Boot backend for a small business service request management system.

## Tech stack
- Java 17+
- Maven
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- H2 database

## How to run
1. Install Java 17+ and Maven.
2. Open the project folder.
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. The application starts on:
   - API: http://localhost:8080
   - H2 console: http://localhost:8080/h2-console

## Default admin user
The application seeds a default admin user on startup if it does not already exist.

- Email: `admin@example.com`
- Password: `admin123`

You can change these values in `application.properties`:
- `app.seed.admin.email`
- `app.seed.admin.password`
- `app.seed.admin.full-name`

## H2 connection settings
- JDBC URL: `jdbc:h2:mem:servicerequestdb`
- Username: `sa`
- Password: empty

## Authentication
This project uses HTTP Basic authentication for secured endpoints.

Flow:
1. Register an employee with `/api/auth/register`.
2. Log in with `/api/auth/login` to verify credentials.
3. Use Basic Auth for protected endpoints.
4. Use the seeded admin user for admin-only endpoints.

## Main endpoints
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/users`
- `GET /api/users/employees`
- `PATCH /api/users/{id}/role`
- `PATCH /api/users/{id}/active`
- `POST /api/requests`
- `GET /api/requests`
- `GET /api/requests/{id}`
- `PUT /api/requests/{id}`
- `PATCH /api/requests/{id}/status`
- `PATCH /api/requests/{id}/priority`
- `PATCH /api/requests/{id}/assign`
- `DELETE /api/requests/{id}`
- `POST /api/requests/{requestId}/comments`
- `GET /api/requests/{requestId}/comments`

## Example API calls

### Register employee
```bash
curl -X POST http://localhost:8080/api/auth/register   -H "Content-Type: application/json"   -d '{
    "fullName": "John Employee",
    "email": "john@example.com",
    "password": "secret123"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login   -H "Content-Type: application/json"   -d '{
    "email": "john@example.com",
    "password": "secret123"
  }'
```

### List employees as admin
```bash
curl -X GET http://localhost:8080/api/users/employees   -u admin@example.com:admin123
```

### Create request
```bash
curl -X POST http://localhost:8080/api/requests   -u john@example.com:secret123   -H "Content-Type: application/json"   -d '{
    "title": "Printer not working",
    "description": "Office printer shows paper jam error",
    "customerName": "Alice Brown",
    "customerEmail": "alice@example.com",
    "priority": "HIGH"
  }'
```

### Assign request as admin
```bash
curl -X PATCH http://localhost:8080/api/requests/1/assign   -u admin@example.com:admin123   -H "Content-Type: application/json"   -d '{
    "assignedEmployeeId": 2
  }'
```

### Update request
```bash
curl -X PUT http://localhost:8080/api/requests/1   -u john@example.com:secret123   -H "Content-Type: application/json"   -d '{
    "title": "Printer still not working",
    "description": "Paper jam cleared but printer is now offline",
    "customerName": "Alice Brown",
    "customerEmail": "alice@example.com",
    "priority": "URGENT"
  }'
```
