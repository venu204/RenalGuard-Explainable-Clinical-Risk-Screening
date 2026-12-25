package com.venugopala.renalguard.web;

import com.venugopala.renalguard.service.PatientService;
import com.venugopala.renalguard.service.AuditService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/assessments")
public class AssessmentController {
    private final PatientService patients;
    private final AuditService audit;
    public AssessmentController(PatientService patients, AuditService audit) { this.patients = patients; this.audit = audit; }

    @GetMapping("/new")
    public String form(@RequestParam(required = false) Long patientId, Model model) {
        AssessmentForm form = new AssessmentForm();
        form.setPatientId(patientId);
        model.addAttribute("assessmentForm", form);
        model.addAttribute("patients", patients.listPatients());
        return "assessment-form";
    }
    @PostMapping
    public String assess(@Valid @ModelAttribute AssessmentForm assessmentForm, BindingResult binding, Model model, RedirectAttributes redirect, Authentication auth) {
        if (binding.hasErrors()) { model.addAttribute("patients", patients.listPatients()); return "assessment-form"; }
        var assessment = patients.assess(assessmentForm.getPatientId(), assessmentForm.toValues());
        audit.record(auth.getName(), "CLINICAL_ASSESSMENT_CREATED", "assessment#" + assessment.getId(), assessment.getPatient().getPatientCode());
        redirect.addFlashAttribute("success", "Assessment saved. Review the explainable result below.");
        return "redirect:/assessments/" + assessment.getId();
    }
    @GetMapping("/{id}")
    public String result(@PathVariable Long id, Model model) {
        model.addAttribute("assessment", patients.findAssessment(id));
        return "assessment-result";
    }
}
