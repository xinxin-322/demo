package com.example.servlet;

import com.example.Appointment;
import com.example.Doctor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@WebServlet("/api/appointment/*")
public class AppointmentServlet extends HttpServlet {

    // 模拟数据库 - 存储所有预约
    private static List<Appointment> appointments = new ArrayList<>();

    // 模拟医生数据（可以从DoctorListServlet复用）
    private static List<Doctor> doctors = new ArrayList<>();

    static {
        // 初始化一些预约数据
        appointments.add(new Appointment(
                "A001", "P-10293847", "D102", "王珍", "内科",
                "2025-03-22", "10:00", "已预约", "2025-03-20 09:30"
        ));

        // 初始化医生数据
        doctors.add(new Doctor(
                "D101", "李敏", "主任医师", "心内科", "心内科", 5,
                List.of("09:00", "09:30", "10:00")
        ));
        doctors.add(new Doctor(
                "D102", "王珍", "主任医师", "消化内科", "内科", 2,
                List.of("08:30", "09:00", "11:00")
        ));
        doctors.add(new Doctor(
                "D103", "张立", "主治医师", "骨科", "外科", 8,
                List.of("14:00", "14:30", "15:00")
        ));
        doctors.add(new Doctor(
                "D104", "赵雨", "医师", "儿科", "儿科", 0,
                List.of("09:30", "10:00")
        ));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo();
        Gson gson = new Gson();

        // 获取当前患者的预约列表
        if (pathInfo == null || pathInfo.equals("/")) {
            String patientId = req.getParameter("patientId");
            if (patientId == null) patientId = "P-10293847"; // 默认患者

            String finalPatientId = patientId;
            List<Appointment> patientAppointments = appointments.stream()
                    .filter(a -> a.getPatientId().equals(finalPatientId))
                    .collect(Collectors.toList());

            resp.getWriter().write(gson.toJson(patientAppointments));
        }
        // 获取单个预约详情
        else {
            String appointmentId = pathInfo.substring(1); // 去掉前面的/
            Appointment appointment = appointments.stream()
                    .filter(a -> a.getAppointmentId().equals(appointmentId))
                    .findFirst()
                    .orElse(null);

            if (appointment != null) {
                resp.getWriter().write(gson.toJson(appointment));
            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                resp.getWriter().write("{\"error\":\"预约不存在\"}");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json;charset=UTF-8");

        // 读取请求体中的JSON
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }

        JsonObject json = JsonParser.parseString(sb.toString()).getAsJsonObject();
        String doctorId = json.get("doctorId").getAsString();
        String timeSlot = json.get("timeSlot").getAsString();
        String patientId = json.has("patientId") ? json.get("patientId").getAsString() : "P-10293847";
        String appointmentDate = json.has("appointmentDate") ? json.get("appointmentDate").getAsString() : "2025-03-22";

        // 1. 检查该时段是否已被预约
        boolean isSlotTaken = appointments.stream()
                .anyMatch(a -> a.getDoctorId().equals(doctorId)
                        && a.getTimeSlot().equals(timeSlot)
                        && a.getAppointmentDate().equals(appointmentDate)
                        && !a.getStatus().equals("已取消"));

        if (isSlotTaken) {
            JsonObject error = new JsonObject();
            error.addProperty("success", false);
            error.addProperty("message", "该时间段已被预约");
            resp.getWriter().write(error.toString());
            return;
        }

        // 2. 检查患者是否有未完成的预约（同一时段）
        boolean hasConflict = appointments.stream()
                .anyMatch(a -> a.getPatientId().equals(patientId)
                        && a.getAppointmentDate().equals(appointmentDate)
                        && a.getTimeSlot().equals(timeSlot)
                        && !a.getStatus().equals("已取消"));

        if (hasConflict) {
            JsonObject error = new JsonObject();
            error.addProperty("success", false);
            error.addProperty("message", "您在该时段已有预约");
            resp.getWriter().write(error.toString());
            return;
        }

        // 3. 查找医生信息
        Doctor doctor = doctors.stream()
                .filter(d -> d.getDoctorId().equals(doctorId))
                .findFirst()
                .orElse(null);

        if (doctor == null) {
            JsonObject error = new JsonObject();
            error.addProperty("success", false);
            error.addProperty("message", "医生不存在");
            resp.getWriter().write(error.toString());
            return;
        }

        // 4. 检查号源
        if (doctor.getRemainingSlots() <= 0) {
            JsonObject error = new JsonObject();
            error.addProperty("success", false);
            error.addProperty("message", "该医生号源已满");
            resp.getWriter().write(error.toString());
            return;
        }

        // 5. 创建新预约
        String appointmentId = "A" + System.currentTimeMillis();
        String createTime = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                .format(new java.util.Date());

        Appointment newAppointment = new Appointment(
                appointmentId, patientId, doctorId, doctor.getName(),
                doctor.getDepartment(), appointmentDate, timeSlot, "已预约", createTime
        );

        appointments.add(newAppointment);

        // 6. 减少医生号源（模拟）
        doctor.setRemainingSlots(doctor.getRemainingSlots() - 1);

        // 返回成功响应
        JsonObject success = new JsonObject();
        success.addProperty("success", true);
        success.addProperty("message", "预约成功");
        success.addProperty("appointmentId", appointmentId);

        resp.getWriter().write(success.toString());
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"请指定预约ID\"}");
            return;
        }

        String appointmentId = pathInfo.substring(1);

        // 查找预约
        Appointment appointment = appointments.stream()
                .filter(a -> a.getAppointmentId().equals(appointmentId))
                .findFirst()
                .orElse(null);

        if (appointment == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"预约不存在\"}");
            return;
        }

        // 检查是否可以取消（就诊前2小时）
        // 这里简化处理，直接允许取消
        appointment.setStatus("已取消");

        // 恢复医生号源
        doctors.stream()
                .filter(d -> d.getDoctorId().equals(appointment.getDoctorId()))
                .findFirst()
                .ifPresent(d -> d.setRemainingSlots(d.getRemainingSlots() + 1));

        JsonObject success = new JsonObject();
        success.addProperty("success", true);
        success.addProperty("message", "预约已取消");

        resp.getWriter().write(success.toString());
    }
    // 添加这个静态方法供其他类访问
    public static List<Appointment> getAppointments() {
        return appointments;
    }
}