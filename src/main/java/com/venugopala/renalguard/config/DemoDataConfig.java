package com.venugopala.renalguard.config;

import com.venugopala.renalguard.domain.*;
import com.venugopala.renalguard.repository.AppUserRepository;
import com.venugopala.renalguard.repository.PatientRepository;
import com.venugopala.renalguard.service.PatientService;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DemoDataConfig {
    @Bean
    CommandLineRunner seedDemoData(AppUserRepository users, PatientRepository patients,
                                   PatientService patientService, PasswordEncoder encoder) {
        return args -> {
            if (users.findByEmail("doctor@renalguard.local").isEmpty())
                users.save(new AppUser("doctor@renalguard.local", encoder.encode("Doctor@123"), "Dr. Priya Sharma", UserRole.DOCTOR));
            if (users.findByEmail("admin@renalguard.local").isEmpty())
                users.save(new AppUser("admin@renalguard.local", encoder.encode("Admin@123"), "System Administrator", UserRole.ADMIN));
            if (users.findByEmail("doctor2@renalguard.local").isEmpty())
                users.save(new AppUser("doctor2@renalguard.local", encoder.encode("Doctor2@12345"), "Dr. Ananya Rao", UserRole.DOCTOR));
            if (users.findByEmail("doctor3@renalguard.local").isEmpty())
                users.save(new AppUser("doctor3@renalguard.local", encoder.encode("Doctor3@12345"), "Dr. Arjun Kumar", UserRole.DOCTOR));
            if (!patients.existsByPatientCode("DEMO-LOW-001")) {
                Patient low = patients.save(new Patient("DEMO-LOW-001", "[SYNTHETIC] Kavya N. - Stable", LocalDate.of(1994, 4, 18), "Female", "9000000001"));
                Patient moderate = patients.save(new Patient("DEMO-MOD-001", "[SYNTHETIC] Rohan P. - Moderate", LocalDate.of(1978, 11, 5), "Male", "9000000002"));
                Patient high = patients.save(new Patient("DEMO-HIGH-001", "[SYNTHETIC] Meera S. - High", LocalDate.of(1963, 2, 27), "Female", "9000000003"));
                patientService.assess(low.getId(), values(32, 22.5, 113, 72, 89d, 5.1, .8, 22d, 4.2, 12.9, 4.1, 140d, false, false, false, false));
                patientService.assess(moderate.getId(), values(47, 28.9, 138, 88, 121d, 6.1, 1.1, 32d, 3.9, 13.5, 4.4, 139d, false, true, true, false));
                patientService.assess(high.getId(), values(63, 31.5, 172, 102, 196d, 8.6, 2.0, 68d, 3.3, 10.5, 5.2, 135d, false, true, true, true));
            }
        };
    }
    private AssessmentValues values(Integer age, Double bmi, Integer sbp, Integer dbp, Double glucose, Double hba1c,
                                    Double creatinine, Double urea, Double albumin, Double hemoglobin, Double potassium,
                                    Double sodium, Boolean smoking, Boolean fhDiabetes, Boolean fhHypertension, Boolean fhCkd) {
        return new AssessmentValues(age, bmi, sbp, dbp, glucose, hba1c, creatinine, urea, albumin, hemoglobin,
                potassium, sodium, smoking, fhDiabetes, fhHypertension, fhCkd);
    }
}
