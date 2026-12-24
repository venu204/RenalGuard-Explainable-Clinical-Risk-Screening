# RenalGuard - Java Spring Boot Edition

RenalGuard is an explainable academic clinical risk-screening prototype for chronic kidney disease, diabetes, and hypertension. This version is rebuilt as a **Java-first Spring Boot monolith** to demonstrate practical backend engineering skills for a Java developer role.

> Academic prototype only. It provides screening estimates, not medical diagnoses or treatment advice.

## Why this is a Java developer portfolio project

- Java 21 and Spring Boot 3 application structure
- Spring MVC controllers with Thymeleaf server-rendered views
- Versioned REST endpoint: `POST /api/v1/assessments`
- Spring Security form login and BCrypt password hashing
- Role-aware authorization for doctor and administrator roles
- JPA/Hibernate entities, repositories, transactions, and relational mappings
- Jakarta Bean Validation for assessment inputs
- Layered design: `web -> service -> repository -> domain`
- Deterministic, explainable domain risk engine, isolated behind a service for later replacement by a model-serving adapter
- H2 local persistence in PostgreSQL compatibility mode
- Unit tests for risk engine behaviour

## Architecture

```text
Browser
  -> Spring MVC / Thymeleaf controllers
  -> Service layer (transaction + domain rules)
  -> Spring Data JPA repositories
  -> H2 local database (PostgreSQL-ready configuration)

REST consumers -> /api/v1/assessments -> same service layer
```

## Prerequisites

Install:

- JDK 21
- Apache Maven 3.9 or later

On Windows, after opening Command Prompt as a normal user, you can use:

```cmd
winget install EclipseAdoptium.Temurin.21.JDK
winget install Apache.Maven
```

Close and reopen Command Prompt, then confirm:

```cmd
java -version
mvn -version
```

## Run locally

```cmd
cd "C:\Users\venug\Documents\Codex\2026-10-17\c-users-venug-desktop-4-project\renalguard-java"
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080).

Demo account:

```text
Email: doctor@renalguard.local
Password: Doctor@123
```

The application seeds three clearly labelled synthetic profiles:

- `DEMO-LOW-001` - stable low-risk example
- `DEMO-MOD-001` - moderate-risk example
- `DEMO-HIGH-001` - high-risk example

## Run tests

```cmd
mvn test
```

## REST API sample

The API uses the same validation and service layer as the browser UI.

```http
POST /api/v1/assessments
Content-Type: application/json
```

```json
{
  "patientId": 1,
  "age": 32,
  "bmi": 22.5,
  "systolicBp": 113,
  "diastolicBp": 72,
  "glucose": 89.0,
  "hba1c": 5.1,
  "creatinine": 0.8,
  "urea": 22.0,
  "albumin": 4.2,
  "hemoglobin": 12.9,
  "potassium": 4.1,
  "sodium": 140.0,
  "smoking": false,
  "familyHistoryDiabetes": false,
  "familyHistoryHypertension": false,
  "familyHistoryCkd": false
}
```

## Production upgrade path

For deployment, replace the H2 datasource in `application.yml` with PostgreSQL environment variables, introduce Flyway migrations, move secrets out of source control, add audit logging, and expose the ML inference implementation through a secured internal adapter.
