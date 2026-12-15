
# Clinic API Error Contract

## Overview

This project demonstrates consistent REST API error handling using
Spring Boot ProblemDetail responses.

It includes request DTO validation, a custom appointment-slot
constraint, global exception handling, not-found errors,
double-booking conflicts, and documented error codes.

## Technologies

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Jakarta Bean Validation
- H2 Database
- Maven

## Setup

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Ensure Java 21 or a compatible configured JDK is available.
4. Reload the Maven project.
5. Run ClinicApiErrorContractApplication.java.

Alternatively, run:

    ./mvnw spring-boot:run

On Windows:

    .\mvnw.cmd spring-boot:run

The API runs at:

    http://localhost:8080

## API Endpoints

### Doctors

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/doctors | Create doctor |
| GET | /api/v1/doctors | List doctors |
| GET | /api/v1/doctors/{id} | Get doctor |
| PUT | /api/v1/doctors/{id} | Update doctor |
| DELETE | /api/v1/doctors/{id} | Delete doctor |

### Appointments

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/appointments | Create appointment |
| GET | /api/v1/appointments | List appointments |
| GET | /api/v1/appointments/{id} | Get appointment |
| PUT | /api/v1/appointments/{id} | Update appointment |
| DELETE | /api/v1/appointments/{id} | Delete appointment |

## Appointment Slot Validation

The custom `@ValidAppointmentSlot` annotation checks:

- Appointments must be Monday to Friday.
- Appointment times must be between 09:00 and 16:30.
- Appointment start times must use 30-minute intervals.
- Seconds and nanoseconds must be zero.
- Appointment date and time must also be in the future.

These are the example clinic scheduling rules used by this project.

## Error Response Contract

All handled API errors use Spring's ProblemDetail format.

| Error Code | HTTP Status | Description |
|---|---:|---|
| DOCTOR_NOT_FOUND | 404 | Requested doctor does not exist |
| APPOINTMENT_NOT_FOUND | 404 | Requested appointment does not exist |
| APPOINTMENT_SLOT_CONFLICT | 409 | Doctor already has an appointment at that time |
| VALIDATION_ERROR | 400 | Request DTO or constraint validation failed |
| INVALID_REQUEST | 400 | Invalid JSON or request parameter |
| RESOURCE_CONFLICT | 409 | Database integrity conflict |

### 1. DOCTOR_NOT_FOUND

HTTP 404

    {
      "type": "about:blank",
      "title": "Not Found",
      "status": 404,
      "detail": "Doctor not found with ID: 999",
      "code": "DOCTOR_NOT_FOUND"
    }

### 2. APPOINTMENT_NOT_FOUND

HTTP 404

    {
      "type": "about:blank",
      "title": "Not Found",
      "status": 404,
      "detail": "Appointment not found with ID: 999",
      "code": "APPOINTMENT_NOT_FOUND"
    }

### 3. APPOINTMENT_SLOT_CONFLICT

HTTP 409

    {
      "type": "about:blank",
      "title": "Conflict",
      "status": 409,
      "detail": "This doctor already has an appointment at the selected time",
      "code": "APPOINTMENT_SLOT_CONFLICT"
    }

### 4. VALIDATION_ERROR

HTTP 400

    {
      "type": "about:blank",
      "title": "Bad Request",
      "status": 400,
      "detail": "One or more request fields are invalid",
      "code": "VALIDATION_ERROR",
      "errors": [
        {
          "field": "patientName",
          "message": "Patient name is required"
        }
      ]
    }

### 5. INVALID_REQUEST

HTTP 400

    {
      "type": "about:blank",
      "title": "Bad Request",
      "status": 400,
      "detail": "Request body is missing, malformed, or contains an invalid value",
      "code": "INVALID_REQUEST"
    }

### 6. RESOURCE_CONFLICT

HTTP 409

    {
      "type": "about:blank",
      "title": "Conflict",
      "status": 409,
      "detail": "The request conflicts with an existing database record",
      "code": "RESOURCE_CONFLICT"
    }

## Database

The project uses an in-memory H2 database.

H2 console:

    http://localhost:8080/h2-console

JDBC URL:

    jdbc:h2:mem:clinicdb

Username: sa

Password: (blank)
