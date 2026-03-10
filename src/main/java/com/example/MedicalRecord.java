package com.example;

public class MedicalRecord {
    private String recordId;
    private String patientId;
    private String doctorName;
    private String diagnosisDate;
    private String diagnosisResult;
    private String prescription;
    private String status;

    public MedicalRecord(String recordId, String patientId, String doctorName, String diagnosisDate,
                         String diagnosisResult, String prescription, String status) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.doctorName = doctorName;
        this.diagnosisDate = diagnosisDate;
        this.diagnosisResult = diagnosisResult;
        this.prescription = prescription;
        this.status = status;
    }

    // Getters and Setters
    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public String getDiagnosisDate() { return diagnosisDate; }
    public void setDiagnosisDate(String diagnosisDate) { this.diagnosisDate = diagnosisDate; }
    public String getDiagnosisResult() { return diagnosisResult; }
    public void setDiagnosisResult(String diagnosisResult) { this.diagnosisResult = diagnosisResult; }
    public String getPrescription() { return prescription; }
    public void setPrescription(String prescription) { this.prescription = prescription; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}