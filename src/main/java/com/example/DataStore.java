package com.example;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<Patient> patients = new ArrayList<>();
    public static List<Doctor> doctors = new ArrayList<>();
    public static List<Appointment> appointments = new ArrayList<>();
    public static List<MedicalRecord> medicalRecords = new ArrayList<>();
    public static List<Drug> drugs = new ArrayList<>();
    public static List<Prescription> prescriptions = new ArrayList<>();
    public static List<Schedule> schedules = new ArrayList<>();
    public static List<ExamOrder> examOrders = new ArrayList<>();
    public static List<Payment> payments = new ArrayList<>();

    static {
        // 初始化患者
        patients.add(new Patient("P-10293847", "张明伟", 38, "男", "139****2210", "职工医保", "青霉素过敏"));
        patients.add(new Patient("P-002", "李丽", 28, "女", "138****1234", "居民医保", "无"));

        // 初始化医生
        doctors.add(new Doctor("D101", "李敏", "主任医师", "心内科", "心内科", 5, List.of("09:00", "09:30", "10:00")));
        doctors.add(new Doctor("D102", "王珍", "主任医师", "消化内科", "内科", 2, List.of("08:30", "09:00", "11:00")));
        doctors.add(new Doctor("D103", "张立", "主治医师", "骨科", "外科", 8, List.of("14:00", "14:30", "15:00")));
        doctors.add(new Doctor("D104", "赵雨", "医师", "儿科", "儿科", 0, List.of("09:30", "10:00")));

        // 初始化预约
        appointments.add(new Appointment("A001", "P-10293847", "D102", "王珍", "内科", "2025-03-22", "10:00", "已预约", "2025-03-20 09:30"));
        appointments.add(new Appointment("A002", "P-002", "D101", "李敏", "心内科", "2025-03-22", "09:00", "已预约", "2025-03-21 14:20"));

        // 初始化病历
        medicalRecords.add(new MedicalRecord("M-2301", "P-10293847", "刘欣", "2025-03-10", "高血压2级", "硝苯地平控释片 30mg*7片", "已完成"));
        medicalRecords.add(new MedicalRecord("M-2290", "P-002", "陈力", "2025-02-15", "急性上呼吸道感染", "感冒清热颗粒 3盒", "已完成"));

        // 初始化药品（添加价格）
        drugs.add(new Drug("DR001", "硝苯地平控释片", "30mg*7片", 45.5, 100, 20, "辉瑞"));
        drugs.add(new Drug("DR002", "感冒清热颗粒", "12袋/盒", 28.0, 50, 10, "同仁堂"));
        drugs.add(new Drug("DR003", "阿莫西林", "0.5g*20粒", 35.8, 200, 50, "联邦制药"));
        drugs.add(new Drug("DR004", "布洛芬", "0.3g*24片", 22.5, 150, 30, "新华制药"));
        // 初始化处方（空，可后续添加）

        // 初始化排班
        schedules.add(new Schedule("D101", "李敏", "心内科", "2025-03-22", "上午", "09:00-12:00"));
        schedules.add(new Schedule("D102", "王珍", "内科", "2025-03-22", "下午", "14:00-17:00"));
        schedules.add(new Schedule("D103", "张立", "外科", "2025-03-22", "上午", "08:00-11:30"));
        schedules.add(new Schedule("D104", "赵雨", "儿科", "2025-03-22", "下午", "13:30-16:30"));

        // 初始化检查检验
        examOrders.add(new ExamOrder("E001", "P-10293847", "张明伟", "D101", "血常规", "2025-03-19", "已出", "白细胞6.2，血红蛋白145", "正常"));
        examOrders.add(new ExamOrder("E002", "P-002", "李丽", "D102", "肝功能", "2025-03-20", "待出", null, null));

        // 初始化缴费记录
        // 初始化缴费记录（添加关联处方ID）
        payments.add(new Payment("F2025032001", "P-10293847", "张明伟", "诊疗费",
                300.00, 210.00, 90.00, "未支付", "2025-03-20", new ArrayList<>(), "职工医保"));
        payments.add(new Payment("F2025031805", "P-002", "李丽", "药品费",
                126.50, 88.50, 38.00, "已支付", "2025-03-18", new ArrayList<>(), "居民医保"));
    }
}