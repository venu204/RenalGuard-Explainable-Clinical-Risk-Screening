package com.venugopala.renalguard.service;

import com.venugopala.renalguard.domain.*;
import com.venugopala.renalguard.repository.AssessmentRepository;
import com.venugopala.renalguard.repository.PatientRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PatientService {
    private final PatientRepository patients;
    private final AssessmentRepository assessments;
    private final RiskAssessmentService riskEngine;

    public PatientService(PatientRepository patients, AssessmentRepository assessments, RiskAssessmentService riskEngine) {
        this.patients = patients; this.assessments = assessments; this.riskEngine = riskEngine;
    }
    @Transactional(readOnly = true)
    public List<Patient> listPatients() { return patients.findAllByOrderByFullNameAsc(); }
    @Transactional(readOnly = true)
    public Patient findPatient(Long id) { return patients.findById(id).orElseThrow(() -> new IllegalArgumentException("Patient not found")); }
    public Patient savePatient(Patient patient) { return patients.save(patient); }
    public Assessment assess(Long patientId, AssessmentValues values) {
        Assessment assessment = new Assessment(findPatient(patientId));
        assessment.apply(values, riskEngine.evaluate(values));
        return assessments.save(assessment);
    }
    @Transactional(readOnly = true)
    public List<Assessment> history(Long patientId) { return assessments.findByPatientIdOrderByAssessedAtDesc(patientId); }
    @Transactional(readOnly = true)
    public List<Assessment> recentAssessments() { return assessments.findTop8ByOrderByAssessedAtDesc(); }
    @Transactional(readOnly = true)
    public Assessment findAssessment(Long id) {
        return assessments.findById(id).orElseThrow(() -> new IllegalArgumentException("Assessment not found"));
    }
}
