package com.example.servlet.doctor;

import com.example.MedicalRecord;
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

@WebServlet("/api/doctor/medical-records")
public class MedicalRecordListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");

        String patientQuery = req.getParameter("patient");

        List<MedicalRecord> records = DataStore.medicalRecords;

        if (patientQuery != null && !patientQuery.isEmpty()) {
            records = records.stream()
                    .filter(r -> DataStore.patients.stream()
                            .anyMatch(p -> (p.getPatientId().contains(patientQuery) || p.getName().contains(patientQuery))
                                    && p.getPatientId().equals(r.getPatientId())))
                    .collect(Collectors.toList());
        }

        JsonArray array = new JsonArray();
        for (MedicalRecord r : records) {
            JsonObject jo = new JsonObject();
            jo.addProperty("recordId", r.getRecordId());
            String patientName = DataStore.patients.stream()
                    .filter(p -> p.getPatientId().equals(r.getPatientId()))
                    .findFirst().map(Patient::getName).orElse("未知");
            jo.addProperty("patientName", patientName);
            jo.addProperty("diagnosis", r.getDiagnosisResult());
            jo.addProperty("date", r.getDiagnosisDate());
            array.add(jo);
        }

        resp.getWriter().write(new Gson().toJson(array));
    }
}