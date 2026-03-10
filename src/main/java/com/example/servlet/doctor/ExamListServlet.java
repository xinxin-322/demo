package com.example.servlet.doctor;

import com.example.ExamOrder;
import com.example.DataStore;
import com.example.Patient;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/exams")
public class ExamListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");

        List<ExamOrder> exams = DataStore.examOrders;

        JsonArray array = new JsonArray();
        for (ExamOrder e : exams) {
            JsonObject jo = new Gson().toJsonTree(e).getAsJsonObject();
            String patientName = DataStore.patients.stream()
                    .filter(p -> p.getPatientId().equals(e.getPatientId()))
                    .findFirst().map(Patient::getName).orElse("未知");
            jo.addProperty("patientName", patientName);
            array.add(jo);
        }

        resp.getWriter().write(array.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");

        BufferedReader reader = req.getReader();
        JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

        String patientId = json.get("patientId").getAsString();
        String item = json.get("item").getAsString();
        String date = json.get("date").getAsString();

        ExamOrder order = new ExamOrder();
        order.setExamId("E" + System.currentTimeMillis());
        order.setPatientId(patientId);
        order.setDoctorId("D101"); // 当前医生ID
        order.setItem(item);
        order.setExamDate(date);
        order.setStatus("待出");

        // 补充患者姓名（可选）
        String patientName = DataStore.patients.stream()
                .filter(p -> p.getPatientId().equals(patientId))
                .findFirst().map(Patient::getName).orElse("未知");
        order.setPatientName(patientName);

        DataStore.examOrders.add(order);

        JsonObject result = new JsonObject();
        result.addProperty("success", true);
        result.addProperty("message", "开单成功");
        resp.getWriter().write(result.toString());
    }
}