package com.venugopala.renalguard.web;

import com.venugopala.renalguard.domain.AssessmentValues;
import jakarta.validation.constraints.*;

public class AssessmentForm {
    @NotNull private Long patientId;
    @NotNull @Min(1) @Max(120) private Integer age;
    @DecimalMin("10.0") @DecimalMax("80.0") private Double bmi;
    @Min(50) @Max(260) private Integer systolicBp;
    @Min(30) @Max(180) private Integer diastolicBp;
    @DecimalMin("20.0") @DecimalMax("800.0") private Double glucose;
    @DecimalMin("2.0") @DecimalMax("20.0") private Double hba1c;
    @DecimalMin("0.1") @DecimalMax("20.0") private Double creatinine;
    @DecimalMin("1.0") @DecimalMax("300.0") private Double urea;
    @DecimalMin("0.1") @DecimalMax("8.0") private Double albumin;
    @DecimalMin("3.0") @DecimalMax("25.0") private Double hemoglobin;
    @DecimalMin("2.0") @DecimalMax("8.0") private Double potassium;
    @DecimalMin("110.0") @DecimalMax("170.0") private Double sodium;
    private Boolean smoking = false;
    private Boolean familyHistoryDiabetes = false;
    private Boolean familyHistoryHypertension = false;
    private Boolean familyHistoryCkd = false;

    public AssessmentValues toValues() { return new AssessmentValues(age, bmi, systolicBp, diastolicBp, glucose, hba1c, creatinine, urea, albumin, hemoglobin, potassium, sodium, smoking, familyHistoryDiabetes, familyHistoryHypertension, familyHistoryCkd); }
    public Long getPatientId() { return patientId; } public void setPatientId(Long v) { patientId = v; }
    public Integer getAge() { return age; } public void setAge(Integer v) { age = v; }
    public Double getBmi() { return bmi; } public void setBmi(Double v) { bmi = v; }
    public Integer getSystolicBp() { return systolicBp; } public void setSystolicBp(Integer v) { systolicBp = v; }
    public Integer getDiastolicBp() { return diastolicBp; } public void setDiastolicBp(Integer v) { diastolicBp = v; }
    public Double getGlucose() { return glucose; } public void setGlucose(Double v) { glucose = v; }
    public Double getHba1c() { return hba1c; } public void setHba1c(Double v) { hba1c = v; }
    public Double getCreatinine() { return creatinine; } public void setCreatinine(Double v) { creatinine = v; }
    public Double getUrea() { return urea; } public void setUrea(Double v) { urea = v; }
    public Double getAlbumin() { return albumin; } public void setAlbumin(Double v) { albumin = v; }
    public Double getHemoglobin() { return hemoglobin; } public void setHemoglobin(Double v) { hemoglobin = v; }
    public Double getPotassium() { return potassium; } public void setPotassium(Double v) { potassium = v; }
    public Double getSodium() { return sodium; } public void setSodium(Double v) { sodium = v; }
    public Boolean getSmoking() { return smoking; } public void setSmoking(Boolean v) { smoking = v; }
    public Boolean getFamilyHistoryDiabetes() { return familyHistoryDiabetes; } public void setFamilyHistoryDiabetes(Boolean v) { familyHistoryDiabetes = v; }
    public Boolean getFamilyHistoryHypertension() { return familyHistoryHypertension; } public void setFamilyHistoryHypertension(Boolean v) { familyHistoryHypertension = v; }
    public Boolean getFamilyHistoryCkd() { return familyHistoryCkd; } public void setFamilyHistoryCkd(Boolean v) { familyHistoryCkd = v; }
}
