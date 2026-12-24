package com.venugopala.renalguard.repository;

import com.venugopala.renalguard.domain.Patient;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findAllByOrderByFullNameAsc();
    boolean existsByPatientCode(String patientCode);
}
