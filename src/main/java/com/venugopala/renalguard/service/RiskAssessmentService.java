package com.venugopala.renalguard.service;

import com.venugopala.renalguard.domain.AssessmentValues;
import com.venugopala.renalguard.domain.RiskLevel;
import com.venugopala.renalguard.domain.RiskResult;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Explainable, deterministic scoring adapter. Replaceable with a model-serving
 * adapter when a clinically approved model is available.
 */
@Service
public class RiskAssessmentService {
    public RiskResult evaluate(AssessmentValues input) {
        List<String> ckdFactors = new ArrayList<>();
        List<String> diabetesFactors = new ArrayList<>();
        List<String> hypertensionFactors = new ArrayList<>();

        double ckd = scoreCkd(input, ckdFactors);
        double diabetes = scoreDiabetes(input, diabetesFactors);
        double hypertension = scoreHypertension(input, hypertensionFactors);
        double icrri = round((ckd * 0.40) + (diabetes * 0.30) + (hypertension * 0.30));
        RiskLevel level = levelFor(icrri);

        String explanation = "Risk contributors: " + String.join("; ", combine(ckdFactors, diabetesFactors, hypertensionFactors))
                + ". This academic score supports screening only and is not a diagnosis.";
        return new RiskResult(ckd, diabetes, hypertension, icrri, level, explanation);
    }

    private double scoreCkd(AssessmentValues v, List<String> factors) {
        double score = ageContribution(v.age(), 10);
        if (above(v.creatinine(), 1.2)) { score += 35; factors.add("raised creatinine"); }
        if (above(v.urea(), 40)) { score += 12; factors.add("raised urea"); }
        if (below(v.albumin(), 3.5)) { score += 12; factors.add("low albumin"); }
        if (above(v.systolicBp(), 140)) { score += 10; factors.add("elevated blood pressure"); }
        if (Boolean.TRUE.equals(v.familyHistoryCkd())) { score += 10; factors.add("family history of CKD"); }
        return cap(score);
    }

    private double scoreDiabetes(AssessmentValues v, List<String> factors) {
        double score = ageContribution(v.age(), 7);
        if (above(v.glucose(), 125)) { score += 38; factors.add("raised glucose"); }
        if (above(v.hba1c(), 6.4)) { score += 30; factors.add("raised HbA1c"); }
        if (above(v.bmi(), 30)) { score += 10; factors.add("high BMI"); }
        if (Boolean.TRUE.equals(v.familyHistoryDiabetes())) { score += 10; factors.add("family history of diabetes"); }
        return cap(score);
    }

    private double scoreHypertension(AssessmentValues v, List<String> factors) {
        double score = ageContribution(v.age(), 8);
        if (above(v.systolicBp(), 160)) { score += 45; factors.add("high systolic pressure"); }
        else if (above(v.systolicBp(), 140)) { score += 28; factors.add("elevated systolic pressure"); }
        if (above(v.diastolicBp(), 90)) { score += 18; factors.add("high diastolic pressure"); }
        if (Boolean.TRUE.equals(v.smoking())) { score += 10; factors.add("smoking history"); }
        if (Boolean.TRUE.equals(v.familyHistoryHypertension())) { score += 10; factors.add("family history of hypertension"); }
        return cap(score);
    }

    private List<String> combine(List<String>... lists) {
        List<String> all = new ArrayList<>();
        for (List<String> list : lists) for (String factor : list) if (!all.contains(factor)) all.add(factor);
        return all.isEmpty() ? List.of("no major supplied risk contributors") : all;
    }
    private boolean above(Number value, double threshold) { return value != null && value.doubleValue() > threshold; }
    private boolean below(Number value, double threshold) { return value != null && value.doubleValue() < threshold; }
    private double ageContribution(Integer age, double multiplier) { return age != null && age >= 55 ? multiplier : 0; }
    private double cap(double value) { return round(Math.min(value, 100)); }
    private double round(double value) { return Math.round(value * 10.0) / 10.0; }
    private RiskLevel levelFor(double score) {
        if (score >= 75) return RiskLevel.CRITICAL;
        if (score >= 55) return RiskLevel.HIGH;
        if (score >= 30) return RiskLevel.MODERATE;
        return RiskLevel.LOW;
    }
}
