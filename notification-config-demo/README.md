# Spring Boot 3 – Java 21 Configuration Demo

## 1. Project Overview

This project demonstrates a Spring Boot 3 application using Java 21.

It implements type-safe configuration management using Java records, configuration validation, separate development and production profiles, and Java 21 virtual threads.

The application configures SMS and email providers using Spring Boot's `@ConfigurationProperties`.

## 2. Technologies Used

- Java 21
- Spring Boot 3.5.16
- Maven
- Spring Web
- Jakarta Bean Validation
- Spring Boot Configuration Processor
- YAML and Properties Configuration

## 3. Features Implemented

### 3.1 SMS and Email Configuration Properties

SMS and email provider settings are mapped to a Java record named `ProviderProperties`.

The configuration uses:

- `@ConfigurationProperties(prefix = "app.providers")`
- `@ConfigurationPropertiesScan`
- `@Validated`
- `@Valid`

Validation annotations include:

| Annotation | Purpose |
|---|---|
| `@NotNull` | Ensures required configuration objects are present |
| `@NotBlank` | Rejects empty or blank strings |
| `@Email` | Validates email address format |
| `@Min` | Validates minimum email port |
| `@Max` | Validates maximum email port |
| `@Valid` | Enables validation of nested records |

The Java record provides immutable configuration data without requiring manually written getters and setters.

### 3.2 Development and Production Profiles

The application supports separate development and production environments.

| Configuration | Development | Production |
|---|---|---|
| Active profile | dev | prod |
| Server port | 8080 | 8081 |
| SMS provider | dev-sms-provider | production-sms-provider |
| Email provider | dev-email-provider | production-email-provider |
| Credentials | Demonstration values | Environment variables |

The configuration is separated into:

- `application.properties` – Common application configuration and default profile.
- `application-dev.yml` – Development-specific configuration.
- `application-prod.yml` – Production-specific configuration.

Spring Boot automatically loads the appropriate profile-specific configuration.

Production credentials are supplied through environment variables and are not stored in the source code.

### 3.3 Java 21 Virtual Threads

Virtual threads are enabled using the following configuration in `application.properties`:

```properties
spring.threads.virtual.enabled=true
spring.main.keep-alive=true
```

Virtual threads were introduced in Java 21.

They are lightweight threads managed by the JVM rather than directly corresponding to operating-system threads.

**Benefits:**

- Lower resource overhead when handling large numbers of concurrent tasks.
- Improved scalability for blocking I/O operations.
- Support for a simpler thread-per-request programming model.
- Better resource utilization for applications with many concurrent requests.

Virtual threads do not automatically make CPU-intensive operations faster.

The `spring.main.keep-alive=true` property helps prevent premature JVM shutdown when the application uses virtual threads.

## 4. Project Structure

```text
notification-config-demo/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── notificationconfig/
│   │   │               ├── config/
│   │   │               │   └── ProviderProperties.java
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   └── ProviderController.java
│   │   │               │
│   │   │               └── NotificationConfigDemoApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-dev.yml
│   │       └── application-prod.yml
│   │
│   └── test/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 5. Prerequisites

Before running the application, ensure the following are installed:

- Java Development Kit (JDK) 21
- IntelliJ IDEA
- Maven Wrapper included in the project

## 6. Build the Application

Open the project in IntelliJ IDEA and reload Maven dependencies.

Run the following command on Windows:

```powershell
.\mvnw.cmd clean package
```

On Linux or macOS:

```bash
./mvnw clean package
```

A successful build displays:

```text
BUILD SUCCESS
```

## 7. Running the Development Profile

The development profile uses local demonstration configuration.

### IntelliJ IDEA

1. Open Run → Edit Configurations.
2. Create a Spring Boot run configuration.
3. Select `NotificationConfigDemoApplication` as the main class.
4. Set Active profiles to `dev`.
5. Set the JRE to Java 21.
6. Run the application.

Alternatively, on Windows:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

The development application runs on port 8080.

**Development API:**

http://localhost:8080/api/providers

Expected response:

```json
{
  "activeProfiles": ["dev"],
  "smsProvider": "dev-sms-provider",
  "emailProvider": "dev-email-provider",
  "virtualThreadsEnabled": true
}
```

## 8. Running the Production Profile

The production profile uses environment variables for sensitive provider settings.

### Required Environment Variables

Configure the following environment variables in the IntelliJ production run configuration:

```text
SMS_API_KEY=production-sms-test-key
EMAIL_HOST=smtp.example.com
EMAIL_PORT=587
EMAIL_USERNAME=production-user
EMAIL_PASSWORD=production-test-password
EMAIL_FROM=noreply@example.com
```

### IntelliJ IDEA

1. Open Run → Edit Configurations.
2. Create another Spring Boot run configuration.
3. Select `NotificationConfigDemoApplication`.
4. Set Active profiles to `prod`.
5. Set the environment variables listed above.
6. Run the application.

Alternatively, on Windows PowerShell:

```powershell
$env:SMS_API_KEY="production-sms-test-key"
$env:EMAIL_HOST="smtp.example.com"
$env:EMAIL_PORT="587"
$env:EMAIL_USERNAME="production-user"
$env:EMAIL_PASSWORD="production-test-password"
$env:EMAIL_FROM="noreply@example.com"

.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=prod"
```

The production application runs on port 8081.

**Production API:**

http://localhost:8081/api/providers

Expected provider information:

```json
{
  "activeProfiles": ["prod"],
  "smsProvider": "production-sms-provider",
  "emailProvider": "production-email-provider",
  "virtualThreadsEnabled": true
}
```

The production credentials above are demonstration values only. Real credentials must be stored securely and must never be committed to Git.

## 9. REST API Endpoint

### GET /api/providers

This endpoint returns the configured provider information.

**Response fields:**

- `activeProfiles` – Currently active Spring profile.
- `smsProvider` – Configured SMS provider name.
- `emailProvider` – Configured email provider name.
- `virtualThreadsEnabled` – Virtual-thread configuration status.

The API does not expose sensitive provider credentials.

## 10. Running Both Profiles

The development and production instances can run simultaneously because they use different ports.

| Application | Profile | Port |
|---|---|---|
| Development | dev | 8080 |
| Production | prod | 8081 |

Verify the applications using:

- Development: http://localhost:8080/api/providers
- Production: http://localhost:8081/api/providers

Both instances use the same application code with different configuration settings.

## 11. What I Learned

Through this assignment, I learned:

1. Creating a Spring Boot 3 project using Java 21.
2. Using Java records for configuration properties.
3. Binding YAML configuration to Java objects using `@ConfigurationProperties`.
4. Validating configuration using Jakarta Bean Validation.
5. Creating development and production profiles.
6. Managing sensitive production settings using environment variables.
7. Enabling Java 21 virtual threads in Spring Boot.
8. Running multiple Spring Boot instances using different profiles and ports.
9. Building and testing applications using Maven.

## 12. Conclusion

This assignment demonstrates configuration management in Spring Boot 3 using Java 21.

It covers validated configuration properties, separate development and production profiles, environment-based credentials, and virtual threads.

The project provides a foundation for building configurable and scalable Spring Boot applications.