package com.example;

import java.util.ArrayList;
import java.util.List;

public class Payment {
    private String paymentNo;
    private String patientId;
    private String patientName;
    private String expenseType;
    private double totalAmount;
    private double insuranceAmount;
    private double selfAmount;
    private String status;
    private String paymentDate;
    private List<String> prescriptionIds;
    private String insuranceType;

    // 新增：药品明细列表
    private List<PaymentDrugItem> drugItems;

    public Payment() {
        this.prescriptionIds = new ArrayList<>();
        this.drugItems = new ArrayList<>();
    }

    public Payment(String paymentNo, String patientId, String patientName, String expenseType,
                   double totalAmount, double insuranceAmount, double selfAmount,
                   String status, String paymentDate, List<String> prescriptionIds, String insuranceType) {
        this.paymentNo = paymentNo;
        this.patientId = patientId;
        this.patientName = patientName;
        this.expenseType = expenseType;
        this.totalAmount = totalAmount;
        this.insuranceAmount = insuranceAmount;
        this.selfAmount = selfAmount;
        this.status = status;
        this.paymentDate = paymentDate;
        this.prescriptionIds = prescriptionIds != null ? prescriptionIds : new ArrayList<>();
        this.insuranceType = insuranceType;
        this.drugItems = new ArrayList<>();
    }

    // 内部类：药品明细
    public static class PaymentDrugItem {
        private String drugName;
        private String spec;
        private int quantity;
        private double price;
        private double subtotal;
        private String prescriptionId;

        public PaymentDrugItem(String drugName, String spec, int quantity, double price, double subtotal, String prescriptionId) {
            this.drugName = drugName;
            this.spec = spec;
            this.quantity = quantity;
            this.price = price;
            this.subtotal = subtotal;
            this.prescriptionId = prescriptionId;
        }

        // Getters and Setters
        public String getDrugName() { return drugName; }
        public void setDrugName(String drugName) { this.drugName = drugName; }
        public String getSpec() { return spec; }
        public void setSpec(String spec) { this.spec = spec; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        public double getSubtotal() { return subtotal; }
        public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
        public String getPrescriptionId() { return prescriptionId; }
        public void setPrescriptionId(String prescriptionId) { this.prescriptionId = prescriptionId; }
    }

    // Getters and Setters
    public String getPaymentNo() { return paymentNo; }
    public void setPaymentNo(String paymentNo) { this.paymentNo = paymentNo; }
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getExpenseType() { return expenseType; }
    public void setExpenseType(String expenseType) { this.expenseType = expenseType; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public double getInsuranceAmount() { return insuranceAmount; }
    public void setInsuranceAmount(double insuranceAmount) { this.insuranceAmount = insuranceAmount; }
    public double getSelfAmount() { return selfAmount; }
    public void setSelfAmount(double selfAmount) { this.selfAmount = selfAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPaymentDate() { return paymentDate; }
    public void setPaymentDate(String paymentDate) { this.paymentDate = paymentDate; }
    public List<String> getPrescriptionIds() { return prescriptionIds; }
    public void setPrescriptionIds(List<String> prescriptionIds) { this.prescriptionIds = prescriptionIds; }
    public String getInsuranceType() { return insuranceType; }
    public void setInsuranceType(String insuranceType) { this.insuranceType = insuranceType; }
    public List<PaymentDrugItem> getDrugItems() { return drugItems; }
    public void setDrugItems(List<PaymentDrugItem> drugItems) { this.drugItems = drugItems; }
}