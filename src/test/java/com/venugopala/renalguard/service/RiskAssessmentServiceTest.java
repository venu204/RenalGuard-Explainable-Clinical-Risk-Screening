package com.venugopala.renalguard.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.venugopala.renalguard.domain.AssessmentValues;
import com.venugopala.renalguard.domain.RiskLevel;
import org.junit.jupiter.api.Test;

class RiskAssessmentServiceTest {
    private final RiskAssessmentService service = new RiskAssessmentService();

    @Test
    void highRiskProfileProducesHighOrCriticalResultWithExplanation() {
        var input = new AssessmentValues(63, 31.5, 172, 102, 196.0, 8.6, 2.0, 68.0,
                3.3, 10.5, 5.2, 135.0, false, true, true, true);
        var result = service.evaluate(input);

        assertThat(result.riskLevel()).isIn(RiskLevel.HIGH, RiskLevel.CRITICAL);
        assertThat(result.icrri()).isGreaterThan(55.0);
        assertThat(result.explanation()).contains("creatinine");
    }

    @Test
    void stableProfileProducesLowRisk() {
        var input = new AssessmentValues(32, 22.5, 113, 72, 89.0, 5.1, .8, 22.0,
                4.2, 12.9, 4.1, 140.0, false, false, false, false);
        var result = service.evaluate(input);

        assertThat(result.riskLevel()).isEqualTo(RiskLevel.LOW);
        assertThat(result.icrri()).isLessThan(30.0);
    }
}
