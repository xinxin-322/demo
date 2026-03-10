package com.example;

import java.util.List;

public class Doctor {
    private String doctorId;
    private String name;
    private String title;
    private String specialty;
    private String department;
    private int remainingSlots;
    private List<String> timeSlots;

    public Doctor(String doctorId, String name, String title, String specialty, String department, int remainingSlots, List<String> timeSlots) {
        this.doctorId = doctorId;
        this.name = name;
        this.title = title;
        this.specialty = specialty;
        this.department = department;
        this.remainingSlots = remainingSlots;
        this.timeSlots = timeSlots;
    }

    // Getters and Setters
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public int getRemainingSlots() { return remainingSlots; }
    public void setRemainingSlots(int remainingSlots) { this.remainingSlots = remainingSlots; }
    public List<String> getTimeSlots() { return timeSlots; }
    public void setTimeSlots(List<String> timeSlots) { this.timeSlots = timeSlots; }
}