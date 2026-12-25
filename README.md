# RenalGuard — Java Spring Boot MCA Project

RenalGuard is an academic clinical screening workflow prototype built to demonstrate Java and Spring engineering: layered services, role-based access control, JPA persistence, server-rendered screens, a REST endpoint, validation, auditability, and an explainable screening rules service.

> Academic prototype only. Risk values are educational estimates, not diagnoses or treatment guidance.

## Technology

- Java 21 and Spring Boot 3.4.3
- Spring MVC and Thymeleaf
- Spring Security with role-based authorization and BCrypt
- Spring Data JPA / Hibernate
- H2 file database for local use (PostgreSQL-compatible mode)
- Jakarta Bean Validation
- JUnit 5 and Spring Boot Test dependencies

## Role responsibilities

| Doctor | Administrator |
|---|---|
| Create patient records | Create doctor accounts |
| Enter clinical measurements and save screening assessments | Enable/disable doctor access |
| Review patient history, estimates, risk category, and explanations | Review operational counts and recent audit activity |
| Use the secured assessment API | No patient or clinical assessment access |

The role boundary is enforced by Spring Security on the server. The landing page differs by role. Administrators cannot open the patient, assessment, or assessment API paths. Doctors cannot open `/admin/**`. Administrators cannot create administrator accounts through the UI.

## Run locally on Windows

Prerequisites: JDK 21 and Apache Maven. If Maven is not on `Path`, set the location in PowerShell for this window:

```powershell
$maven = 'C:\tools\apache-maven-3.10.3\apache-maven-3.10.3'
& "$maven\bin\mvn.cmd" -version
```

From the extracted project folder:

```powershell
& "$maven\bin\mvn.cmd" spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). Keep the terminal open; press Ctrl+C there to stop the server.

## Local demonstration accounts

| Role | Email | Password | Landing page |
|---|---|---|---|
| Doctor | `doctor@renalguard.local` | `Doctor@123` | `/dashboard` |
| Doctor | `doctor2@renalguard.local` | `Doctor2@12345` | `/dashboard` |
| Doctor | `doctor3@renalguard.local` | `Doctor3@12345` | `/dashboard` |
| Administrator | `admin@renalguard.local` | `Admin@123` | `/admin` |

These seeded credentials are for local demonstration only. Do not use them in a shared or public deployment. Administrators can provision additional doctor accounts from the administration console.

The app seeds three clearly synthetic patients: `DEMO-LOW-001`, `DEMO-MOD-001`, and `DEMO-HIGH-001`.

## Important paths

- Doctor dashboard: `/dashboard`
- Patient records: `/patients`
- New assessment: `/assessments/new`
- Administration console: `/admin`
- Assessment API: `POST /api/v1/assessments` (Doctor role required)
- H2 console: `/h2-console` (local development only)

## Architecture

```text
Browser / REST client
        -> Spring Security role checks
        -> MVC controllers and request validation
        -> Application services
           -> explainable screening rules (clinical workflow)
           -> account governance and audit (admin workflow)
        -> Spring Data JPA repositories
        -> H2 local database
```

Project package layout:

```text
src/main/java/com/venugopala/renalguard/
  config/      security and synthetic demo data
  domain/      JPA entities and risk value objects
  repository/  Spring Data interfaces
  service/     clinical, account, and audit operations
  web/         MVC controllers, forms, and REST API
src/main/resources/templates/  Thymeleaf views
src/main/resources/static/     CSS
src/test/                      service tests
docs/POSTGRADUATE_PROJECT_DESIGN.md
```

See `docs/POSTGRADUATE_PROJECT_DESIGN.md` for role rationale, route matrix, workflows, architecture, audit model, limitations, and viva explanation.

## REST request example

The API is protected by Doctor authentication and uses the same validation and service logic as the browser assessment form.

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

## Academic and production limitations

The risk engine is a deterministic educational rules service, not a validated predictive model. The demo has a shared patient workspace for doctors and does not implement patient ownership or tenant isolation. Audit events improve accountability but are not tamper-proof. A production version would require validated clinical methods, clinical governance, PostgreSQL migrations, access and patient scoping, MFA, secure account invitation and password-rotation flows, immutable audit storage, encrypted transport, secret management, backups, and deployment-specific security review. Disable the H2 console outside local development.
