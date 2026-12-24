package com.venugopala.renalguard.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "patients")
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 40)
    private String patientCode;
    @Column(nullable = false)
    private String fullName;
    @Column(nullable = false)
    private LocalDate dateOfBirth;
    @Column(nullable = false, length = 20)
    private String gender;
    private String contactNumber;

    protected Patient() { }
    public Patient(String patientCode, String fullName, LocalDate dateOfBirth, String gender, String contactNumber) {
        this.patientCode = patientCode; this.fullName = fullName; this.dateOfBirth = dateOfBirth;
        this.gender = gender; this.contactNumber = contactNumber;
    }
    public Long getId() { return id; }
    public String getPatientCode() { return patientCode; }
    public String getFullName() { return fullName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public String getGender() { return gender; }
    public String getContactNumber() { return contactNumber; }
}
