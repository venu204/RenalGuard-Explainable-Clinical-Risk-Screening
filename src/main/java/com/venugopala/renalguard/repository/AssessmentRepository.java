package com.venugopala.renalguard.repository;

import com.venugopala.renalguard.domain.Assessment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssessmentRepository extends JpaRepository<Assessment, Long> {
    List<Assessment> findTop8ByOrderByAssessedAtDesc();
    List<Assessment> findByPatientIdOrderByAssessedAtDesc(Long patientId);
}
