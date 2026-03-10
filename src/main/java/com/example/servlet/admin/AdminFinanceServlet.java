package com.example.servlet.admin;

import com.example.Payment;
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
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/api/admin/payments")
public class AdminFinanceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");

        String patientQuery = req.getParameter("patient");

        List<Payment> payments = DataStore.payments;

        if (patientQuery != null && !patientQuery.isEmpty()) {
            // 按患者ID或姓名筛选
            payments = payments.stream()
                    .filter(p -> {
                        Patient patient = DataStore.patients.stream()
                                .filter(pat -> pat.getPatientId().equals(p.getPatientId()))
                                .findFirst().orElse(null);
                        if (patient == null) return false;
                        return patient.getPatientId().contains(patientQuery) ||
                                patient.getName().contains(patientQuery);
                    })
                    .collect(Collectors.toList());
        }

        // 补充患者姓名
        JsonArray array = new JsonArray();
        for (Payment p : payments) {
            JsonObject jo = new Gson().toJsonTree(p).getAsJsonObject();
            String patientName = DataStore.patients.stream()
                    .filter(pat -> pat.getPatientId().equals(p.getPatientId()))
                    .findFirst().map(Patient::getName).orElse("未知");
            jo.addProperty("patientName", patientName);
            array.add(jo);
        }

        resp.getWriter().write(array.toString());
    }
}