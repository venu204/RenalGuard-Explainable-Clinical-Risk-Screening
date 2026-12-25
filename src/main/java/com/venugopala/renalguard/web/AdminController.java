package com.venugopala.renalguard.web;

import com.venugopala.renalguard.domain.UserRole;
import com.venugopala.renalguard.repository.AppUserRepository;
import com.venugopala.renalguard.repository.AssessmentRepository;
import com.venugopala.renalguard.service.AuditService;
import com.venugopala.renalguard.service.UserManagementService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final AppUserRepository users;
    private final AssessmentRepository assessments;
    private final AuditService audit;
    private final UserManagementService userManagement;

    public AdminController(AppUserRepository users, AssessmentRepository assessments,
                           AuditService audit, UserManagementService userManagement) {
        this.users = users; this.assessments = assessments; this.audit = audit; this.userManagement = userManagement;
    }

    @GetMapping
    public String dashboard(Model model) {
        populate(model);
        return "admin-dashboard";
    }

    @PostMapping("/doctors")
    public String createDoctor(@Valid @ModelAttribute("doctorForm") DoctorAccountForm form,
                               BindingResult binding, Authentication auth, Model model,
                               RedirectAttributes redirect) {
        if (binding.hasErrors()) { populate(model); return "admin-dashboard"; }
        try {
            var doctor = userManagement.createDoctor(form.getFullName(), form.getEmail(), form.getTemporaryPassword());
            audit.record(auth.getName(), "DOCTOR_ACCOUNT_CREATED", "user#" + doctor.getId(), doctor.getEmail());
            redirect.addFlashAttribute("success", "Doctor account created. Share the temporary password securely and ask the doctor to change it.");
        } catch (IllegalArgumentException ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/admin";
    }

    @PostMapping("/doctors/{id}/status")
    public String setDoctorStatus(@PathVariable Long id, @RequestParam boolean enabled,
                                  Authentication auth, RedirectAttributes redirect) {
        try {
            var doctor = userManagement.setDoctorEnabled(id, enabled);
            audit.record(auth.getName(), enabled ? "DOCTOR_ACCOUNT_ENABLED" : "DOCTOR_ACCOUNT_DISABLED",
                    "user#" + doctor.getId(), doctor.getEmail());
            redirect.addFlashAttribute("success", enabled ? "Doctor account enabled." : "Doctor account disabled.");
        } catch (IllegalArgumentException ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/admin";
    }

    private void populate(Model model) {
        if (!model.containsAttribute("doctorForm")) model.addAttribute("doctorForm", new DoctorAccountForm());
        model.addAttribute("users", users.findAllByOrderByFullNameAsc());
        model.addAttribute("doctorCount", users.countByRole(UserRole.DOCTOR));
        model.addAttribute("activeDoctorCount", users.countByRoleAndEnabledTrue(UserRole.DOCTOR));
        model.addAttribute("assessmentCount", assessments.count());
        model.addAttribute("auditCount", audit.count());
        model.addAttribute("events", audit.recentEvents());
    }
}
