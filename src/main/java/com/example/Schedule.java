package com.example;

public class Schedule {
    private String doctorId;
    private String doctorName;
    private String dept;
    private String workDate;
    private String shift;      // 上午/下午
    private String timeRange;

    public Schedule(String doctorId, String doctorName, String dept, String workDate, String shift, String timeRange) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.dept = dept;
        this.workDate = workDate;
        this.shift = shift;
        this.timeRange = timeRange;
    }

    // Getters and Setters
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }
    public String getWorkDate() { return workDate; }
    public void setWorkDate(String workDate) { this.workDate = workDate; }
    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }
    public String getTimeRange() { return timeRange; }
    public void setTimeRange(String timeRange) { this.timeRange = timeRange; }
}