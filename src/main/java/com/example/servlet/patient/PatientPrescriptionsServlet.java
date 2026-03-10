package com.example.servlet.patient;

import com.example.Prescription;
import com.example.DataStore;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/api/patient/prescriptions")
public class PatientPrescriptionsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String patientId = req.getParameter("patientId");
        if (patientId == null || patientId.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"缺少患者ID\"}");
            return;
        }

        System.out.println("查询患者处方，patientId=" + patientId); // 调试日志

        List<Prescription> prescriptions = DataStore.prescriptions.stream()
                .filter(p -> p.getPatientId() != null && p.getPatientId().equals(patientId))
                .collect(Collectors.toList());

        System.out.println("找到处方数量：" + prescriptions.size()); // 调试日志

        resp.getWriter().write(new Gson().toJson(prescriptions));
    }
}