# Employee Management Microservice (employee-service)

RESTful crud microservice for employee management developed in **Java 17** and **Spring Boot 3.3** following best practices for development and microservices architecture.

---

## Architecture and Technology Stack
The project follows a decoupled layered architecture (`Controller` -> `Service` -> `Repository` -> `DB`).

* **Language:** Java 17
* **Framework:** Spring Boot 3.3
* **Database:** H2 In-Memory Database
* **Testing:** JUnit 5, Mockito
* **Containers & CI/CD:** Docker

---

## Prerequisites

* Git
* JDK 17 installed and configured
* Maven 3.9+
* Docker (optional for running in a container)

---

## Environment Variables

The service allows for the injection of security and database credentials via environment variables (includes default values ​​for local development):
| Variable | Description | Default value |
| :--- | :--- | :--- |
| `SECURITY_USER` | User for HTTP Basic authentication | `admin` |
| `SECURITY_PASSWORD` | Password for HTTP Basic authentication | `admin` |
| `DB_USERNAME` | H2 database user | `admin` |
| `DB_PASSWORD` | H2 database password | `admin` |
---

## Installation and Local Execution

### Option 1: Local Execution with Maven
### Clone the repository:
```bash
git clone https://github.com/Dante-zan/employee-service.git
cd employee-service
```
### Compile the project and run tests:
```bash
mvn clean package
```
### Start the application:
```bash
mvn spring-boot:run
```

### Option 2: Execution with Docker
```bash
docker build -t employee-service:1.0.0 .
docker run -d --name employee-service -p 8080:8080 employee-service:1.0.0
```

---

### API Documentation and Testing
* **Health Check Actuator:** `http://localhost:8080/actuator/health`
* **H2 Console:** `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:employees_db`, User: `admin`, Password: `admin`)
* **Postman Collection:** Once the project is running, import the file Employee_Service_API located in the collection folder to test it using Postman.
* **Evidences:** Evidence (screenshots) showing that it works correctly can be found in the evidence folder.
* **OpenAPI JSON Specification:** OpenAPI Json specification can be found in the swagger folder.

---

## Main Endpoints

All endpoints under `/api/vi/employees` require **Basic Auth**.

| Method | Route | Description | HTTP Status |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/vi/employees` | Lists all registered employees | `200 OK` / `401 Unauthorized` |
| `GET` | `/api/vi/employees/{id}` | Retrieves details for an employee by ID | `200 OK` / `401 Unauthorized` |
| `POST` | `/api/vi/employees` | Adds one or more employees (batch operation) | `201 Created` / `400 Bad Request` / `401 Unauthorized` |
| `PUT` | `/api/vi/employees/{id}` | Performs a partial or full update of an employee | `200 OK` / `400 Bad Request` / `401 Unauthorized` / `404 Not Found` |
| `DELETE` | `/api/vi/employees/{id}` | Deletes an employee by ID | `204 No Content` / `404 Not Found` / `401 Unauthorized` |
| `GET` | `/api/vi/employees/search?name={name}` | Searches for employees by partial name match | `200 OK` / `401 Unauthorized` |

---

## API Contract (Request & Response)
### 1. Retrieve complete list of employees
**`GET /api/v1/employees`**

* **Response (`200 OK`):**
```json
[
  {
    "id": 1,
    "firstName": "Carlos",
    "secondName": "Alberto",
    "paternalLastName": "Gomez",
    "maternalLastName": "Perez",
    "age": 30,
    "gender": "MASCULINO",
    "birthDate": "15-05-1994",
    "position": "Senior Java Developer",
    "active": true
  },
  {
    "id": 2,
    "firstName": "Maria",
    "secondName": "Fernanda",
    "paternalLastName": "Lopez",
    "maternalLastName": "Ruiz",
    "age": 28,
    "gender": "FEMENINO",
    "birthDate": "22-08-1996",
    "position": "QA Automation Engineer",
    "active": true
  }
]
```

---

### 2. Retrieve employee details by ID
**`GET /api/v1/employees/{id}`**

* **Response (`200 OK`):**
```json
{
  "id": 1,
  "firstName": "Carlos",
  "secondName": "Alberto",
  "paternalLastName": "Gomez",
  "maternalLastName": "Perez",
  "age": 30,
  "gender": "MASCULINO",
  "birthDate": "15-05-1994",
  "position": "Senior Java Developer",
  "active": true
}
```

---

### 3. Partial search by name
**`GET /api/v1/employees/search?name=Carlos`**

* **Response (`200 OK`):**
```json
[
  {
    "id": 1,
    "firstName": "Carlos",
    "secondName": "Alberto",
    "paternalLastName": "Gomez",
    "maternalLastName": "Perez",
    "age": 30,
    "gender": "MASCULINO",
    "birthDate": "15-05-1994",
    "position": "Senior Java Developer",
    "active": true
  }
]
```

---

### 4. Insert one or multiple employees
**`POST /api/v1/employees`**

* **Request Body:**
```json
[
  {
    "firstName": "Carlos",
    "secondName": "Alberto",
    "paternalLastName": "Gomez",
    "maternalLastName": "Perez",
    "age": 30,
    "gender": "MASCULINO",
    "birthDate": "15-05-1994",
    "position": "Senior Java Developer",
    "active": true
  }
]
```

* **Response (`201 Created`):**
```json
[
  {
    "id": 1,
    "firstName": "Carlos",
    "secondName": "Alberto",
    "paternalLastName": "Gomez",
    "maternalLastName": "Perez",
    "age": 30,
    "gender": "MASCULINO",
    "birthDate": "15-05-1994",
    "position": "Senior Java Developer",
    "active": true
  }
]
```

---

### 5. Fully or partially update an employee
**`PUT /api/v1/employees/{id}`**

* **Request Body:**
```json
{
  "firstName": "Carlos",
  "secondName": "Alberto",
  "paternalLastName": "Gomez",
  "maternalLastName": "Perez",
  "age": 30,
  "gender": "MASCULINO",
  "birthDate": "15-05-1994",
  "position": "Tech Lead",
  "active": true
}
```

* **Response (`200 OK`):**
```json
{
  "id": 1,
  "firstName": "Carlos",
  "secondName": "Alberto",
  "paternalLastName": "Gomez",
  "maternalLastName": "Perez",
  "age": 30,
  "gender": "MASCULINO",
  "birthDate": "15-05-1994",
  "position": "Tech Lead",
  "active": true
}
```

---

### 6. Delete an employee by ID
**`DELETE /api/v1/employees/{id}`**

* **Response (`204 No Content`):**
*(No response body)*

---

## Usage Examples (cURL)

### 1. Create one or multiple employees (`POST /api/v1/employees`)
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -u "admin:admin" \
  -H "Content-Type: application/json" \
  -d '[
    {
      "firstName": "Ana",
      "middleName": "María",
      "lastName": "López",
      "secondLastName": "Ruiz",
      "age": 30,
      "gender": "FEMENINO",
      "birthDate": "14-08-1996",
      "position": "Ingeniera DevSecOps",
      "active": true
    }
  ]'
```

### 2. Retrieve all employees (`GET /api/v1/employees`)
```bash
curl -X GET http://localhost:8080/api/v1/employees -u "admin:admin"
```

### 3. Search by partial name (`GET /api/v1/employees/search?name={name}`)
```bash
curl -X GET "http://localhost:8080/api/v1/employees/search?name=Ana" -u "admin:admin"
```

### 4. Partially update an employee (`PUT /api/v1/employees/{id}`)
```bash
curl -X PUT http://localhost:8080/api/v1/employees/1 \
  -u "admin:admin" \
  -H "Content-Type: application/json" \
  -d '{
    "middleName": "Maria",
    "position": "Lead DevSecOps Architect"
  }'
```

### 5. Delete an employee (`DELETE /api/v1/employees/{id}`)
```bash
curl -X DELETE http://localhost:8080/api/v1/employees/1 -u "admin:admin"
```

### 6. Get an employee by ID (`GET /api/v1/employees/{id}`)
```bash
curl -X GET http://localhost:8080/api/v1/employees/1 -u "admin:admin"
```

---

## Observability and Traceability
Every HTTP request passes through `HeaderLoggingFilter`, which logs incoming headers and reflects the API information in project logs.