package com.venugopala.renalguard.web;

import com.venugopala.renalguard.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/assessments")
public class AssessmentController {
    private final PatientService patients;
    public AssessmentController(PatientService patients) { this.patients = patients; }

    @GetMapping("/new")
    public String form(@RequestParam(required = false) Long patientId, Model model) {
        AssessmentForm form = new AssessmentForm();
        form.setPatientId(patientId);
        model.addAttribute("assessmentForm", form);
        model.addAttribute("patients", patients.listPatients());
        return "assessment-form";
    }
    @PostMapping
    public String assess(@Valid @ModelAttribute AssessmentForm assessmentForm, BindingResult binding, Model model, RedirectAttributes redirect) {
        if (binding.hasErrors()) { model.addAttribute("patients", patients.listPatients()); return "assessment-form"; }
        var assessment = patients.assess(assessmentForm.getPatientId(), assessmentForm.toValues());
        redirect.addFlashAttribute("success", "Assessment saved. Review the explainable result below.");
        return "redirect:/assessments/" + assessment.getId();
    }
    @GetMapping("/{id}")
    public String result(@PathVariable Long id, Model model) {
        model.addAttribute("assessment", patients.findAssessment(id));
        return "assessment-result";
    }
}
