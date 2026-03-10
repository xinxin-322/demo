package com.example.servlet.doctor;

import com.example.Appointment;
import com.example.DataStore;
import com.example.Patient;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/api/doctor/dashboard")
public class DoctorDashboardServlet extends HttpServlet {

    // 假设当前登录医生ID（实际应从Session获取）
    private static final String CURRENT_DOCTOR_ID = "D101";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");

        String today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);

        List<Appointment> allAppointments = DataStore.appointments.stream()
                .filter(a -> a.getDoctorId().equals(CURRENT_DOCTOR_ID))
                .collect(Collectors.toList());

        List<Appointment> todayApps = allAppointments.stream()
                .filter(a -> a.getAppointmentDate().equals(today))
                .collect(Collectors.toList());

        long todayFinished = todayApps.stream()
                .filter(a -> "已完成".equals(a.getStatus()))
                .count();

        long waiting = allAppointments.stream()
                .filter(a -> "已预约".equals(a.getStatus()) && a.getAppointmentDate().compareTo(today) >= 0)
                .count();

        long total = allAppointments.size();

        JsonArray todayArray = new JsonArray();
        for (Appointment a : todayApps) {
            JsonObject jo = new JsonObject();
            jo.addProperty("id", a.getAppointmentId());
            jo.addProperty("time", a.getTimeSlot());
            String patientName = DataStore.patients.stream()
                    .filter(p -> p.getPatientId().equals(a.getPatientId()))
                    .findFirst().map(Patient::getName).orElse("未知");
            jo.addProperty("patientName", patientName);
            jo.addProperty("status", a.getStatus());
            todayArray.add(jo);
        }

        JsonObject result = new JsonObject();
        result.addProperty("todayPatients", todayFinished);
        result.addProperty("waitingPatients", waiting);
        result.addProperty("totalAppointments", total);
        result.add("todayAppointments", todayArray);

        resp.getWriter().write(new Gson().toJson(result));
    }
}