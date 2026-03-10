package com.example.servlet.doctor;

import com.example.MedicalRecord;
import com.example.DataStore;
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

@WebServlet("/api/doctor/medical-record")
public class MedicalRecordSaveServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");

        BufferedReader reader = req.getReader();
        JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

        // 获取前端传来的数据
        String recordId = json.has("recordId") ? json.get("recordId").getAsString() : null;
        String patientId = json.get("patientId").getAsString();
        String doctorName = json.get("doctorName").getAsString();
        String diagnosisDate = json.get("diagnosisDate").getAsString();
        String diagnosisResult = json.get("diagnosisResult").getAsString();
        String prescription = json.get("prescription").getAsString();
        String status = json.get("status").getAsString();

        MedicalRecord record;

        if (recordId == null || recordId.isEmpty()) {
            // 新建病历
            String newRecordId = "M-" + System.currentTimeMillis();
            record = new MedicalRecord(newRecordId, patientId, doctorName, diagnosisDate,
                    diagnosisResult, prescription, status);
            DataStore.medicalRecords.add(record);
        } else {
            // 更新病历：使用 final 变量解决 lambda 问题
            final String finalRecordId = recordId; // 创建 final 副本

            record = DataStore.medicalRecords.stream()
                    .filter(r -> r.getRecordId().equals(finalRecordId))
                    .findFirst()
                    .orElse(null);

            if (record == null) {
                JsonObject error = new JsonObject();
                error.addProperty("success", false);
                error.addProperty("message", "病历不存在");
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                resp.getWriter().write(error.toString());
                return;
            }

            // 更新现有病历
            record.setDoctorName(doctorName);
            record.setDiagnosisDate(diagnosisDate);
            record.setDiagnosisResult(diagnosisResult);
            record.setPrescription(prescription);
            record.setStatus(status);
        }

        JsonObject result = new JsonObject();
        result.addProperty("success", true);
        result.addProperty("message", "保存成功");
        result.addProperty("recordId", record.getRecordId());
        resp.getWriter().write(result.toString());
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 将 PUT 请求也转发到 doPost 处理
        doPost(req, resp);
    }
}