package com.venugopala.renalguard.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "assessments")
public class Assessment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Patient patient;
    @Column(nullable = false)
    private LocalDateTime assessedAt = LocalDateTime.now();
    private Integer age;
    private Double bmi;
    private Integer systolicBp;
    private Integer diastolicBp;
    private Double glucose;
    private Double hba1c;
    private Double creatinine;
    private Double urea;
    private Double albumin;
    private Double hemoglobin;
    private Double potassium;
    private Double sodium;
    private Boolean smoking;
    private Boolean familyHistoryDiabetes;
    private Boolean familyHistoryHypertension;
    private Boolean familyHistoryCkd;
    private Double ckdProbability;
    private Double diabetesProbability;
    private Double hypertensionProbability;
    private Double icrri;
    @Enumerated(EnumType.STRING)
    private RiskLevel riskLevel;
    @Column(length = 4000)
    private String explanation;

    protected Assessment() { }
    public Assessment(Patient patient) { this.patient = patient; }
    public Long getId() { return id; }
    public Patient getPatient() { return patient; }
    public LocalDateTime getAssessedAt() { return assessedAt; }
    public Integer getAge() { return age; }
    public Double getBmi() { return bmi; }
    public Integer getSystolicBp() { return systolicBp; }
    public Integer getDiastolicBp() { return diastolicBp; }
    public Double getGlucose() { return glucose; }
    public Double getHba1c() { return hba1c; }
    public Double getCreatinine() { return creatinine; }
    public Double getUrea() { return urea; }
    public Double getAlbumin() { return albumin; }
    public Double getHemoglobin() { return hemoglobin; }
    public Double getPotassium() { return potassium; }
    public Double getSodium() { return sodium; }
    public Boolean getSmoking() { return smoking; }
    public Boolean getFamilyHistoryDiabetes() { return familyHistoryDiabetes; }
    public Boolean getFamilyHistoryHypertension() { return familyHistoryHypertension; }
    public Boolean getFamilyHistoryCkd() { return familyHistoryCkd; }
    public Double getCkdProbability() { return ckdProbability; }
    public Double getDiabetesProbability() { return diabetesProbability; }
    public Double getHypertensionProbability() { return hypertensionProbability; }
    public Double getIcrri() { return icrri; }
    public RiskLevel getRiskLevel() { return riskLevel; }
    public String getExplanation() { return explanation; }
    public void apply(AssessmentValues values, RiskResult result) {
        age = values.age(); bmi = values.bmi(); systolicBp = values.systolicBp(); diastolicBp = values.diastolicBp();
        glucose = values.glucose(); hba1c = values.hba1c(); creatinine = values.creatinine(); urea = values.urea();
        albumin = values.albumin(); hemoglobin = values.hemoglobin(); potassium = values.potassium(); sodium = values.sodium();
        smoking = values.smoking(); familyHistoryDiabetes = values.familyHistoryDiabetes();
        familyHistoryHypertension = values.familyHistoryHypertension(); familyHistoryCkd = values.familyHistoryCkd();
        ckdProbability = result.ckdProbability(); diabetesProbability = result.diabetesProbability();
        hypertensionProbability = result.hypertensionProbability(); icrri = result.icrri();
        riskLevel = result.riskLevel(); explanation = result.explanation();
    }
}
