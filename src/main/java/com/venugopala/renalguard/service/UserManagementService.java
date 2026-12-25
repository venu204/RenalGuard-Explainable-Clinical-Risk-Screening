package com.venugopala.renalguard.service;

import com.venugopala.renalguard.domain.AppUser;
import com.venugopala.renalguard.domain.UserRole;
import com.venugopala.renalguard.repository.AppUserRepository;
import java.util.Locale;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserManagementService {
    private final AppUserRepository users;
    private final PasswordEncoder encoder;
    public UserManagementService(AppUserRepository users, PasswordEncoder encoder) {
        this.users = users; this.encoder = encoder;
    }
    public AppUser createDoctor(String fullName, String email, String temporaryPassword) {
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        if (users.findByEmail(normalizedEmail).isPresent()) throw new IllegalArgumentException("An account already uses this email address.");
        return users.save(new AppUser(normalizedEmail, encoder.encode(temporaryPassword), fullName.trim(), UserRole.DOCTOR));
    }
    public AppUser setDoctorEnabled(Long id, boolean enabled) {
        AppUser user = users.findById(id).orElseThrow(() -> new IllegalArgumentException("Account not found."));
        if (user.getRole() != UserRole.DOCTOR) throw new IllegalArgumentException("Only doctor accounts can be changed here.");
        user.setEnabled(enabled);
        return users.save(user);
    }
}
