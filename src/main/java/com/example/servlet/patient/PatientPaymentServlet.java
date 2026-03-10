package com.example.servlet.patient;

import com.example.Payment;
import com.example.DataStore;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/api/patient/payments")
public class PatientPaymentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

        String patientId = req.getParameter("patientId");
        if (patientId == null || patientId.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"缺少患者ID\"}");
            return;
        }

        System.out.println("患者查询费用，patientId=" + patientId);

        List<Payment> payments = DataStore.payments.stream()
                .filter(p -> p.getPatientId() != null && p.getPatientId().equals(patientId))
                .collect(Collectors.toList());

        System.out.println("找到费用数量：" + payments.size());

        resp.getWriter().write(new Gson().toJson(payments));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String paymentNo = req.getParameter("paymentNo");
        if (paymentNo == null || paymentNo.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"缺少支付单号\"}");
            return;
        }

        Payment payment = DataStore.payments.stream()
                .filter(p -> p.getPaymentNo().equals(paymentNo))
                .findFirst()
                .orElse(null);

        if (payment == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"支付单不存在\"}");
            return;
        }

        payment.setStatus("已支付");
        payment.setPaymentDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

        JsonObject result = new JsonObject();
        result.addProperty("success", true);
        result.addProperty("message", "支付成功");
        resp.getWriter().write(result.toString());
    }
}