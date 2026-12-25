package com.venugopala.renalguard.web;

import com.venugopala.renalguard.domain.RiskLevel;
import com.venugopala.renalguard.service.PatientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final PatientService patientService;
    public DashboardController(PatientService patientService) { this.patientService = patientService; }

    @GetMapping("/")
    public String home(Authentication authentication) {
        return authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))
                ? "redirect:/admin" : "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        var recent = patientService.recentAssessments();
        model.addAttribute("recent", recent);
        model.addAttribute("patientCount", patientService.listPatients().size());
        model.addAttribute("highCount", recent.stream().filter(a -> a.getRiskLevel() == RiskLevel.HIGH || a.getRiskLevel() == RiskLevel.CRITICAL).count());
        return "dashboard";
    }

    @GetMapping("/login")
    public String login() { return "login"; }
}
