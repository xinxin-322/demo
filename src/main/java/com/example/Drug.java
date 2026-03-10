package com.example;

public class Drug {
    private String drugId;
    private String name;
    private String spec;
    private double price;        // 药品单价
    private int stock;
    private int warning;
    private String supplier;

    public Drug(String drugId, String name, String spec, double price, int stock, int warning, String supplier) {
        this.drugId = drugId;
        this.name = name;
        this.spec = spec;
        this.price = price;
        this.stock = stock;
        this.warning = warning;
        this.supplier = supplier;
    }

    // Getters and Setters
    public String getDrugId() { return drugId; }
    public void setDrugId(String drugId) { this.drugId = drugId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpec() { return spec; }
    public void setSpec(String spec) { this.spec = spec; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public int getWarning() { return warning; }
    public void setWarning(int warning) { this.warning = warning; }
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
}