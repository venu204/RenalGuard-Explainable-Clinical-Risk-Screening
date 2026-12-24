package com.venugopala.renalguard.web;

import com.venugopala.renalguard.domain.Assessment;
import com.venugopala.renalguard.service.PatientService;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/assessments")
public class AssessmentApiController {
    private final PatientService patients;
    public AssessmentApiController(PatientService patients) { this.patients = patients; }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AssessmentResponse assess(@Valid @RequestBody AssessmentForm form) { return AssessmentResponse.from(patients.assess(form.getPatientId(), form.toValues())); }
    public record AssessmentResponse(Long id, Long patientId, LocalDateTime assessedAt, Double icrri, String riskLevel,
                                     Double ckdProbability, Double diabetesProbability, Double hypertensionProbability,
                                     String explanation) {
        static AssessmentResponse from(Assessment a) {
            return new AssessmentResponse(a.getId(), a.getPatient().getId(), a.getAssessedAt(), a.getIcrri(), a.getRiskLevel().name(),
                    a.getCkdProbability(), a.getDiabetesProbability(), a.getHypertensionProbability(), a.getExplanation());
        }
    }
}
