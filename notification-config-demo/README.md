# Spring Boot 3 – Java 21 Configuration Demo

## Project Overview

This project demonstrates Spring Boot 3 with Java 21, type-safe configuration properties, validation, environment-specific profiles, and virtual threads.

## Technologies Used

- Java 21
- Spring Boot 3.5.16
- Maven
- Spring Web
- Jakarta Bean Validation
- Spring Boot Configuration Processor

## Features Implemented

### 1. Configuration Properties

SMS and email provider settings are mapped to a Java record using `@ConfigurationProperties`.

The `ProviderProperties` record uses validation annotations to validate configuration values.

Validation includes:

- `@NotBlank` – rejects empty strings.
- `@NotNull` – ensures required objects are present.
- `@Email` – validates email addresses.
- `@Min` and `@Max` – validates email port numbers.
- `@Valid` – validates nested configuration records.

### 2. Development and Production Profiles

The application supports two profiles with different configurations.

| Setting | Development | Production |
|---|---|---|
| Profile | dev | prod |
| Server port | 8080 | 8081 |
| SMS provider | dev-sms-provider | production-sms-provider |
| Email provider | dev-email-provider | production-email-provider |
| Credentials | Demo values | Environment variables |

Development configuration is stored in `application-dev.yml`.

Production configuration is stored in `application-prod.yml`.

Production credentials are supplied through environment variables and are not committed to Git.

### 3. Virtual Threads

Virtual threads are enabled using the following configuration:

```yaml
spring:
  threads:
    virtual:
      enabled: true
  main:
    keep-alive: true
```

Virtual threads were introduced in Java 21.

They are lightweight threads managed by the JVM. They help applications handle a large number of concurrent blocking I/O operations efficiently.

Benefits:

- Lower resource overhead compared with large numbers of platform threads.
- Improved scalability for blocking I/O workloads.
- Easier thread-per-request programming.

Virtual threads do not automatically improve CPU-intensive operations.

`spring.main.keep-alive=true` helps prevent premature JVM shutdown when virtual threads are used.

## Project Structure

```text
notification-config-demo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/notificationconfig/
│   │   │       ├── config/
│   │   │       │   └── ProviderProperties.java
│   │   │       ├── controller/
│   │   │       │   └── ProviderController.java
│   │   │       └── NotificationConfigDemoApplication.java
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-dev.yml
│   │       └── application-prod.yml
│   └── test/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Prerequisites

- Java 21
- IntelliJ IDEA
- Maven Wrapper

## Build the Application

On Windows:

```powershell
.\mvnw.cmd clean package
```

On Linux/macOS:

```bash
./mvnw clean package
```

## Run Development Profile

Using IntelliJ IDEA:

1. Open Run Configurations.
2. Create a Spring Boot configuration.
3. Set active profile to `dev`.
4. Run the application.

Alternatively, on Windows:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

Development API:

http://localhost:8080/api/providers

## Run Production Profile

Configure these environment variables in the IntelliJ production run configuration:

```text
SMS_API_KEY=production-sms-test-key
EMAIL_HOST=smtp.example.com
EMAIL_PORT=587
EMAIL_USERNAME=production-user
EMAIL_PASSWORD=production-test-password
EMAIL_FROM=noreply@example.com
```

Set the active profile to `prod` and run the application.

Alternatively, after setting the environment variables in your terminal:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=prod"
```

Production API:

http://localhost:8081/api/providers

The production values above are demonstration values, not real provider credentials.

## API Endpoint

### GET /api/providers

Returns:

- Active application profile.
- Configured SMS provider.
- Configured email provider.
- Virtual threads configuration status.

Sensitive credentials are never exposed by the API.

## Verification

The application can be verified using the following endpoints:

| Profile | URL |
|---|---|
| Development | http://localhost:8080/api/providers |
| Production | http://localhost:8081/api/providers |

Both profiles use different ports so they can run simultaneously.

## What I Learned

- Creating a Spring Boot 3 application using Java 21.
- Using Java records for configuration properties.
- Binding YAML configuration to Java objects.
- Validating configuration using Jakarta Bean Validation.
- Managing environment-specific settings using Spring profiles.
- Using environment variables for production credentials.
- Enabling virtual threads in Spring Boot.
- Running multiple Spring Boot application instances.

## Conclusion

This project demonstrates Spring Boot configuration management, validation, development and production profiles, and Java 21 virtual threads.