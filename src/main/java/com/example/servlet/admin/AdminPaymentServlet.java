package com.example.servlet.admin;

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

@WebServlet("/api/admin/payments/*")
public class AdminPaymentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            // 返回所有未支付记录
            resp.getWriter().write(new Gson().toJson(DataStore.payments));
            return;
        }

        // 获取单个支付单详情
        String paymentNo = pathInfo.substring(1);
        Payment payment = DataStore.payments.stream()
                .filter(p -> p.getPaymentNo().equals(paymentNo))
                .findFirst()
                .orElse(null);

        if (payment == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"支付单不存在\"}");
            return;
        }

        resp.getWriter().write(new Gson().toJson(payment));
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"缺少支付单号\"}");
            return;
        }

        String paymentNo = pathInfo.substring(1);
        Payment payment = DataStore.payments.stream()
                .filter(p -> p.getPaymentNo().equals(paymentNo))
                .findFirst()
                .orElse(null);

        if (payment == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"支付单不存在\"}");
            return;
        }

        // 管理员确认支付
        payment.setStatus("已支付");
        payment.setPaymentDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

        JsonObject result = new JsonObject();
        result.addProperty("success", true);
        result.addProperty("message", "支付确认成功");
        resp.getWriter().write(result.toString());
    }
}