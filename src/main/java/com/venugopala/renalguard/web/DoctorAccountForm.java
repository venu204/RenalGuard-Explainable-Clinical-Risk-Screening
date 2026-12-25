package com.venugopala.renalguard.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DoctorAccountForm {
    @NotBlank @Size(max = 100)
    private String fullName;
    @NotBlank @Email @Size(max = 190)
    private String email;
    @NotBlank @Size(min = 12, max = 72)
    private String temporaryPassword;
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTemporaryPassword() { return temporaryPassword; }
    public void setTemporaryPassword(String temporaryPassword) { this.temporaryPassword = temporaryPassword; }
}
