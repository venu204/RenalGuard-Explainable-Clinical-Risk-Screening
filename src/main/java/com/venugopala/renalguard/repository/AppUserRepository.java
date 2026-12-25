package com.venugopala.renalguard.repository;

import com.venugopala.renalguard.domain.AppUser;
import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmail(String email);
    List<AppUser> findAllByOrderByFullNameAsc();
    long countByRole(com.venugopala.renalguard.domain.UserRole role);
    long countByRoleAndEnabledTrue(com.venugopala.renalguard.domain.UserRole role);
}
