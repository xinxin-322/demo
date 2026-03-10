package com.example;

public class ExamOrder {
    private String examId;
    private String patientId;
    private String patientName;
    private String doctorId;
    private String item;
    private String examDate;
    private String status;
    private String result;
    private String suggestion;

    public ExamOrder() {}

    public ExamOrder(String examId, String patientId, String patientName, String doctorId,
                     String item, String examDate, String status, String result, String suggestion) {
        this.examId = examId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.item = item;
        this.examDate = examDate;
        this.status = status;
        this.result = result;
        this.suggestion = suggestion;
    }

    // Getters and Setters
    public String getExamId() { return examId; }
    public void setExamId(String examId) { this.examId = examId; }
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getItem() { return item; }
    public void setItem(String item) { this.item = item; }
    public String getExamDate() { return examDate; }
    public void setExamDate(String examDate) { this.examDate = examDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    public String getSuggestion() { return suggestion; }
    public void setSuggestion(String suggestion) { this.suggestion = suggestion; }
}