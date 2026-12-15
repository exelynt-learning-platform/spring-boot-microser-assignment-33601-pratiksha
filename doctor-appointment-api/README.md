# Doctor Appointment API

## Overview

Doctor Appointment API is a RESTful Spring Boot application that manages doctors and patient appointments.

The application provides CRUD operations for doctors and appointments, along with pagination, sorting, filtering, request validation, and centralized exception handling.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Web
- MySQL
- MapStruct
- Jakarta Bean Validation
- Maven

## Project Structure

```text
doctor_appointment_api/
├── controller/
│   ├── DoctorController.java
│   └── AppointmentController.java
├── dto/
│   ├── request/
│   └── response/
├── entity/
│   ├── Doctor.java
│   └── Appointment.java
├── enums/
│   └── AppointmentStatus.java
├── exception/
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java
├── mapper/
│   ├── DoctorMapper.java
│   └── AppointmentMapper.java
├── repository/
│   ├── DoctorRepository.java
│   └── AppointmentRepository.java
└── service/
    ├── DoctorService.java
    └── AppointmentService.java
```

## Prerequisites

Install the following:

- JDK 21 or compatible configured Java version
- Maven
- MySQL Server
- IntelliJ IDEA or another Java IDE

## Database Configuration

Create the database:

```sql
CREATE DATABASE doctor_appointment_db;
```

Configure `src/main/resources/application.properties`:

```properties
spring.application.name=doctor-appointment-api

spring.datasource.url=jdbc:mysql://localhost:3306/doctor_appointment_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

## Run the Application

From the project root, execute:

```bash
mvn clean install
```

Then start the application:

```bash
mvn spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

## API Versioning

All API endpoints use the `/api/v1` prefix.

This versioned URL structure allows future API versions to be introduced without breaking existing clients.

## Doctor API Endpoints

| Method | Endpoint | Description | Status |
|---|---|---|---|
| POST | `/api/v1/doctors` | Create doctor | 201 |
| GET | `/api/v1/doctors` | List doctors | 200 |
| GET | `/api/v1/doctors/{id}` | Get doctor by ID | 200 |
| PUT | `/api/v1/doctors/{id}` | Update doctor | 200 |
| DELETE | `/api/v1/doctors/{id}` | Delete doctor | 204 |

### Create Doctor Example

```json
{
  "name": "Dr. Rahul Sharma",
  "specialization": "Cardiology",
  "email": "rahul@example.com",
  "phone": "9876543210"
}
```

## Appointment API Endpoints

| Method | Endpoint | Description | Status |
|---|---|---|---|
| POST | `/api/v1/appointments` | Create appointment | 201 |
| GET | `/api/v1/appointments` | List appointments | 200 |
| GET | `/api/v1/appointments/{id}` | Get appointment by ID | 200 |
| PUT | `/api/v1/appointments/{id}` | Update appointment | 200 |
| DELETE | `/api/v1/appointments/{id}` | Delete appointment | 204 |

### Create Appointment Example

```json
{
  "patientName": "Amit Kumar",
  "patientEmail": "amit@example.com",
  "appointmentDateTime": "2027-01-15T10:30:00",
  "status": "SCHEDULED",
  "doctorId": 1
}
```

Appointment statuses:

- `SCHEDULED`
- `COMPLETED`
- `CANCELLED`

## Pagination, Sorting and Filtering

The listing endpoints support pagination and sorting.

### Doctor Listing

```text
GET /api/v1/doctors?page=0&size=10&sortBy=name&direction=asc
```

Filter doctors by name and specialization:

```text
GET /api/v1/doctors?name=Rahul&specialization=Cardiology
```

### Appointment Listing

```text
GET /api/v1/appointments?page=0&size=10&sortBy=appointmentDateTime&direction=desc
```

Filter appointments by patient name, status and doctor:

```text
GET /api/v1/appointments?patientName=Amit&status=SCHEDULED&doctorId=1
```

## Validation and Exception Handling

The application uses Jakarta Bean Validation to validate incoming request data.

Examples include:

- Doctor name and specialization are required.
- Email addresses must be valid.
- Patient details are required.
- Appointment date and time must be in the future.
- Doctor ID is required for appointments.

A centralized exception handler provides consistent API error responses.

## HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 | Request successful |
| 201 | Resource created |
| 204 | Resource deleted |
| 400 | Invalid request or validation error |
| 404 | Resource not found |
| 409 | Database constraint conflict |

## Future Improvements

- Add authentication and authorization.
- Add automated integration tests.
- Add Swagger/OpenAPI documentation.
- Add appointment availability checks.

## Author

Doctor Appointment API - Spring Boot Assignment
