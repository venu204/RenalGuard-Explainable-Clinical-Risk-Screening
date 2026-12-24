package com.venugopala.renalguard.web;

import com.venugopala.renalguard.domain.Patient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class PatientForm {
    @NotBlank private String patientCode;
    @NotBlank private String fullName;
    @NotNull private LocalDate dateOfBirth;
    @NotBlank private String gender;
    private String contactNumber;
    public Patient toPatient() { return new Patient(patientCode.trim(), fullName.trim(), dateOfBirth, gender, contactNumber); }
    public String getPatientCode() { return patientCode; } public void setPatientCode(String v) { patientCode = v; }
    public String getFullName() { return fullName; } public void setFullName(String v) { fullName = v; }
    public LocalDate getDateOfBirth() { return dateOfBirth; } public void setDateOfBirth(LocalDate v) { dateOfBirth = v; }
    public String getGender() { return gender; } public void setGender(String v) { gender = v; }
    public String getContactNumber() { return contactNumber; } public void setContactNumber(String v) { contactNumber = v; }
}
