package com.example.servlet.doctor;

import com.example.MedicalRecord;
import com.example.DataStore;
import com.example.Patient;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/doctor/medical-record/*")
public class MedicalRecordDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"缺少病历ID\"}");
            return;
        }

        // 方案：使用 final 变量
        final String recordId = pathInfo.substring(1); // 加上 final
        MedicalRecord record = DataStore.medicalRecords.stream()
                .filter(r -> r.getRecordId().equals(recordId))
                .findFirst().orElse(null);

        if (record == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"病历不存在\"}");
            return;
        }

        Gson gson = new Gson();
        JsonObject result = gson.toJsonTree(record).getAsJsonObject();
        String patientName = DataStore.patients.stream()
                .filter(p -> p.getPatientId().equals(record.getPatientId()))
                .findFirst()
                .map(Patient::getName)
                .orElse("未知");
        result.addProperty("patientName", patientName);

        resp.getWriter().write(result.toString());
    }
}