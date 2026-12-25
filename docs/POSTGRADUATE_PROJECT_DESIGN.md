# RenalGuard: Role and Governance Design

## Project scope

RenalGuard is an academic clinical screening and workflow prototype implemented with Java 21, Spring Boot, Spring MVC, Spring Security, Thymeleaf, Spring Data JPA, Bean Validation, and H2. Its outputs are screening estimates and explainability text. They are not diagnoses, treatment decisions, or validated clinical predictions.

## Separation of responsibilities

| Responsibility | Doctor | Administrator |
|---|---:|---:|
| Sign in and view role-specific landing page | Yes | Yes |
| Create patient record | Yes | No |
| Enter measurements and create assessment | Yes | No |
| Review patient history and assessment explanation | Yes | No |
| Create clinician account | No | Yes |
| Enable or disable a doctor account | No | Yes |
| Review system audit events and operational counts | No | Yes |
| Assign the Administrator role through the UI | No | No |

The local seed contains three synthetic doctor accounts (`doctor`, `doctor2`, and `doctor3`) and one administrator account. These credentials exist to demonstrate the role boundaries in a local exam setup. The admin console can provision further doctor accounts.

The administrator is a platform steward rather than a clinician. The UI hides clinical workflows from administrators, while Spring Security enforces the same boundary on the server. The admin account cannot call the assessment REST endpoint. A doctor account cannot open `/admin/**`.

## Authorization map

| Path | Required role | Purpose |
|---|---|---|
| `/` | Authenticated | Redirect to the role-specific home |
| `/dashboard`, `/patients/**`, `/assessments/**` | `DOCTOR` | Clinical workflow |
| `/api/v1/assessments/**` | `DOCTOR` | Validated assessment API |
| `/admin/**` | `ADMIN` | Account governance and audit review |
| `/login`, `/css/**` | Public | Authentication and static styles |

Authorization is applied at the HTTP security filter chain, not only by hiding links in HTML. Login users are loaded from JPA, passwords are stored with BCrypt, and disabled clinician accounts are rejected by Spring Security.

## Main workflows

### Clinical workflow

1. Doctor signs in and lands on the clinical dashboard.
2. Doctor creates or selects a synthetic patient record.
3. Doctor enters measured demographics, vitals, laboratory values, and history indicators.
4. Jakarta Bean Validation rejects invalid inputs before business logic runs.
5. `PatientService` calls `RiskAssessmentService`, persists the assessment, and returns the result.
6. The application displays the composite screening score, disease-wise estimates, risk category, and explanation.
7. The application writes an audit event with actor, action, target identifier, timestamp, and a non-measurement reference.

### Administration workflow

1. Administrator signs in and lands on the separate administration console.
2. Administrator provisions a clinician using a temporary password; the screen only creates the `DOCTOR` role.
3. Administrator can enable or disable clinician access.
4. Every account change is recorded in the audit event table.
5. Administrator reviews active account counts, assessment totals, and recent audit events.

## Architecture

```text
Doctor browser -> Spring Security (DOCTOR) -> MVC controllers -> PatientService
                                                        -> RiskAssessmentService
                                                        -> JPA repositories -> H2

Admin browser  -> Spring Security (ADMIN) -> AdminController -> UserManagementService
                                                        -> AuditService -> JPA repositories

Doctor API     -> Spring Security (DOCTOR) -> AssessmentApiController -> PatientService
```

The service layer owns application operations. The risk engine is a deterministic, explainable academic rules service. It is isolated so that a future project iteration can use a separately validated inference adapter without moving security or persistence responsibilities into the model code.

## Audit model

The `audit_events` table records the authenticated actor email, action code, target reference, short safe detail, and event time. It currently captures patient-record creation, assessment creation through the UI/API, and clinician account provisioning/status changes. Clinical measurements are intentionally excluded from audit details. This demonstrates accountability but is not tamper-evident: a production system would need append-only controls, retention policy, access monitoring, and an external or cryptographically protected log store.

## Data model additions

```text
AppUser (role, enabled) 1 --- * AuditEvent (actor email is a captured identity)
Patient 1 --- * Assessment
```

`AppUser.enabled` controls whether a clinician can authenticate. `AuditEvent` is a separate entity so an administrator can review operational actions without needing access to clinical measurement fields.

## Security and design limitations

- Demo credentials are for local academic use only; replace them before any shared deployment.
- H2 is used for local startup. A deployment should use PostgreSQL, migrations, encrypted transport, secret management, backups, and monitoring.
- Patient ownership and fine-grained clinic/tenant boundaries are not implemented. All doctor accounts can use the shared demo clinical workspace.
- There is no patient consent workflow, identity verification, clinical validation, or regulatory assessment.
- Risk rules and probabilities are educational and have not been clinically calibrated.
- Account provisioning uses an admin-supplied temporary password; production work should add invitation tokens, mandatory password rotation, MFA, and recovery controls.
- The H2 console is enabled for local development and should be disabled in a deployment profile.

## Viva explanation

The Doctor and Administrator roles have different business responsibilities and separate server-enforced permissions. Doctors perform clinical screening tasks, while administrators govern account access and inspect audit activity. This follows least privilege: a user receives only the routes and actions needed for their job. The design uses Spring Security role checks, persisted account status, BCrypt password encoding, validation at the web boundary, service-layer business logic, and audit records for sensitive operations.
