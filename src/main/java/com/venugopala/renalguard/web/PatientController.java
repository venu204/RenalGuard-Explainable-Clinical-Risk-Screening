package com.venugopala.renalguard.web;

import com.venugopala.renalguard.repository.PatientRepository;
import com.venugopala.renalguard.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/patients")
public class PatientController {
    private final PatientService patients;
    private final PatientRepository patientRepository;
    public PatientController(PatientService patients, PatientRepository patientRepository) { this.patients = patients; this.patientRepository = patientRepository; }

    @GetMapping
    public String list(Model model) { model.addAttribute("patients", patients.listPatients()); return "patients"; }
    @GetMapping("/new")
    public String createForm(Model model) { model.addAttribute("patientForm", new PatientForm()); return "patient-form"; }
    @PostMapping
    public String create(@Valid @ModelAttribute PatientForm patientForm, BindingResult binding, RedirectAttributes redirect) {
        if (!binding.hasFieldErrors("patientCode") && patientRepository.existsByPatientCode(patientForm.getPatientCode())) {
            binding.rejectValue("patientCode", "duplicate", "Patient code already exists");
        }
        if (binding.hasErrors()) return "patient-form";
        patients.savePatient(patientForm.toPatient());
        redirect.addFlashAttribute("success", "Patient created successfully.");
        return "redirect:/patients";
    }
    @GetMapping("/{id}/history")
    public String history(@PathVariable Long id, Model model) {
        model.addAttribute("patient", patients.findPatient(id));
        model.addAttribute("history", patients.history(id));
        return "history";
    }
}
