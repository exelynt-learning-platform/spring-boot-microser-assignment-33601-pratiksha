
# API Documentation and Holiday Lookup - Review

## Overview

This project provides OpenAPI documentation for the Clinic Appointment API and integrates the Nager.Date public holidays API.

Spring RestClient is used as the underlying HTTP client, with the holiday API exposed through a Spring @HttpExchange interface.

Appointments are rejected when their date falls on a nationwide Indian public holiday.

## Technologies

- Java 21
- Spring Boot 3
- Spring Web
- Spring Validation
- Spring RestClient
- Spring HTTP Interface (@HttpExchange)
- Springdoc OpenAPI
- Swagger UI
- Nager.Date API
- Maven

## Endpoint Summary

| HTTP Method | Endpoint | Description | Success Status |
|---|---|---|---|
| GET | /api/v1/holidays/{year}?countryCode=IN | Retrieves public holidays for a country and year | 200 OK |
| POST | /api/v1/appointments | Creates an appointment after holiday validation | 201 Created |
| GET | /api/v1/appointments | Retrieves all appointments | 200 OK |
| GET | /api/v1/appointments/{id} | Retrieves an appointment by UUID | 200 OK |

## Error Responses

| Error Code | HTTP Status | Description |
|---|---|---|
| VALIDATION_ERROR | 400 | Request validation failed |
| INVALID_REQUEST | 400 | Invalid appointment date |
| PUBLIC_HOLIDAY | 409 | Appointment date is a public holiday |
| APPOINTMENT_NOT_FOUND | 404 | Appointment does not exist |
| HOLIDAY_PROVIDER_ERROR | 502 | Public holiday provider is unavailable |

## Public Holiday Integration

Provider: https://date.nager.at

API endpoint:

GET /api/v3/PublicHolidays/{year}/{countryCode}

Country code: IN

The application uses RestClientAdapter and HttpServiceProxyFactory to expose the external API through the PublicHolidayClient @HttpExchange interface.

## Appointment Validation

Before creating an appointment:

1. Validate the patient name.
2. Validate the appointment date and time.
3. Reject dates in the past.
4. Retrieve public holidays for the appointment year.
5. Reject nationwide public holidays with HTTP 409.
6. Save valid appointments.

## OpenAPI Documentation

Swagger UI:

http://localhost:8080/swagger-ui/index.html

OpenAPI JSON:

http://localhost:8080/v3/api-docs

OpenAPI YAML:

http://localhost:8080/v3/api-docs.yaml

The exported OpenAPI specification is committed as openapi.yaml.

## Storage Note

Appointments are stored in an in-memory ConcurrentHashMap for demonstration purposes. Data is not persisted after application restart.
