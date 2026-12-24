package com.venugopala.renalguard.domain;

public record AssessmentValues(
        Integer age, Double bmi, Integer systolicBp, Integer diastolicBp, Double glucose,
        Double hba1c, Double creatinine, Double urea, Double albumin, Double hemoglobin,
        Double potassium, Double sodium, Boolean smoking, Boolean familyHistoryDiabetes,
        Boolean familyHistoryHypertension, Boolean familyHistoryCkd) { }
