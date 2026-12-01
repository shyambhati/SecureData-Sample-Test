package com.example.sample.model;

import info.shyamkumar.securedata.annotation.Masked;

public class PatientRecord {

    private String patientName;
    private String diagnosis;

    @Masked(prefixLength = 0, suffixLength = 4, maskSymbol = '#')
    private String nationalId;

    @Masked(prefixLength = 3, suffixLength = 3, maskSymbol = '*')
    private String insurancePolicyNumber;

    @Masked(type = "PHONE")
    private String emergencyContact;

    @Masked(type = "EMAIL")
    private String patientEmail;

    public PatientRecord() {
    }

    public PatientRecord(String patientName, String diagnosis, String nationalId,
                         String insurancePolicyNumber, String emergencyContact, String patientEmail) {
        this.patientName = patientName;
        this.diagnosis = diagnosis;
        this.nationalId = nationalId;
        this.insurancePolicyNumber = insurancePolicyNumber;
        this.emergencyContact = emergencyContact;
        this.patientEmail = patientEmail;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getInsurancePolicyNumber() {
        return insurancePolicyNumber;
    }

    public void setInsurancePolicyNumber(String insurancePolicyNumber) {
        this.insurancePolicyNumber = insurancePolicyNumber;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public String getPatientEmail() {
        return patientEmail;
    }

    public void setPatientEmail(String patientEmail) {
        this.patientEmail = patientEmail;
    }
}
