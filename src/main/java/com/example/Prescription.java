package com.example;

public class Prescription {
    private String id;
    private String patientId;
    private String patientName;
    private String doctorId;
    private String doctorName;
    private String drugId;
    private String drugName;
    private int quantity;
    private double price;        // 药品单价
    private double totalAmount;   // 总金额
    private String prescribeTime;
    private String paymentId;

    // 构造方法（可选，使用setter更方便）
    public Prescription() {}

    // 全参构造（可选）
    public Prescription(String id, String patientId, String patientName, String doctorId, String doctorName,
                        String drugId, String drugName, int quantity, String prescribeTime) {
        this.id = id;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.drugId = drugId;
        this.drugName = drugName;
        this.quantity = quantity;
        this.prescribeTime = prescribeTime;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public String getDrugId() { return drugId; }
    public void setDrugId(String drugId) { this.drugId = drugId; }
    public String getDrugName() { return drugName; }
    public void setDrugName(String drugName) { this.drugName = drugName; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public String getPrescribeTime() { return prescribeTime; }
    public void setPrescribeTime(String prescribeTime) { this.prescribeTime = prescribeTime; }
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
}