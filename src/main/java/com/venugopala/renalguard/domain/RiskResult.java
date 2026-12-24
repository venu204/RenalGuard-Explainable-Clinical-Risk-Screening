package com.venugopala.renalguard.domain;

public record RiskResult(
        double ckdProbability, double diabetesProbability, double hypertensionProbability,
        double icrri, RiskLevel riskLevel, String explanation) { }
