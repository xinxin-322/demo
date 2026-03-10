package com.example.servlet;

import com.example.Appointment;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/api/my-appointments")
public class MyAppointmentsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json;charset=UTF-8");

        String patientId = req.getParameter("patientId");
        if (patientId == null) patientId = "P-10293847";

        String status = req.getParameter("status"); // 可选：筛选状态

        List<Appointment> allAppointments = AppointmentServlet.getAppointments();
        String finalPatientId = patientId;
        List<Appointment> patientAppointments = allAppointments.stream()
                .filter(a -> a.getPatientId().equals(finalPatientId))
                .collect(Collectors.toList());

        if (status != null && !status.isEmpty()) {
            patientAppointments = patientAppointments.stream()
                    .filter(a -> a.getStatus().equals(status))
                    .collect(Collectors.toList());
        }

        Gson gson = new Gson();
        resp.getWriter().write(gson.toJson(patientAppointments));
    }
}