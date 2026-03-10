package com.example.servlet.doctor;

import com.example.*;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/api/doctor/prescription")
public class PrescriptionServlet extends HttpServlet {

    private static final String CURRENT_DOCTOR_ID = "D101";
    private static final String CURRENT_DOCTOR_NAME = "李敏";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        BufferedReader reader = req.getReader();
        JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

        String patientId = json.get("patientId").getAsString();
        String drugId = json.get("drugId").getAsString();
        int quantity = json.get("quantity").getAsInt();

        // 1. 查找药品并检查库存
        Drug drug = DataStore.drugs.stream()
                .filter(d -> d.getDrugId().equals(drugId))
                .findFirst().orElse(null);
        if (drug == null) {
            JsonObject error = new JsonObject();
            error.addProperty("success", false);
            error.addProperty("message", "药品不存在");
            resp.getWriter().write(error.toString());
            return;
        }
        if (drug.getStock() < quantity) {
            JsonObject error = new JsonObject();
            error.addProperty("success", false);
            error.addProperty("message", "库存不足，当前库存：" + drug.getStock());
            resp.getWriter().write(error.toString());
            return;
        }

        // 2. 扣减库存
        drug.setStock(drug.getStock() - quantity);

        // 3. 获取患者信息
        Patient patient = DataStore.patients.stream()
                .filter(p -> p.getPatientId().equals(patientId))
                .findFirst().orElse(null);
        if (patient == null) {
            JsonObject error = new JsonObject();
            error.addProperty("success", false);
            error.addProperty("message", "患者不存在");
            resp.getWriter().write(error.toString());
            return;
        }

        // 4. 计算金额
        double totalAmount = drug.getPrice() * quantity;
        double insuranceAmount = calculateInsurance(totalAmount, patient.getInsuranceType());
        double selfAmount = totalAmount - insuranceAmount;

        // 5. 创建处方记录
        String prescriptionId = "P" + System.currentTimeMillis();
        Prescription p = new Prescription();
        p.setId(prescriptionId);
        p.setPatientId(patientId);
        p.setPatientName(patient.getName());
        p.setDoctorId(CURRENT_DOCTOR_ID);
        p.setDoctorName(CURRENT_DOCTOR_NAME);
        p.setDrugId(drugId);
        p.setDrugName(drug.getName());
        p.setQuantity(quantity);
        p.setPrice(drug.getPrice());
        p.setTotalAmount(totalAmount);
        p.setPrescribeTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        DataStore.prescriptions.add(p);

        // 6. 创建或更新缴费记录（带药品明细）
        String paymentNo = createOrUpdatePaymentWithDetails(patient, p, drug, quantity, totalAmount, insuranceAmount, selfAmount);

        // 7. 设置处方关联的支付单号
        p.setPaymentId(paymentNo);

        JsonObject result = new JsonObject();
        result.addProperty("success", true);
        result.addProperty("message", "开药成功");
        result.addProperty("prescriptionId", p.getId());
        result.addProperty("paymentNo", paymentNo);
        result.addProperty("totalAmount", totalAmount);
        result.addProperty("selfAmount", selfAmount);
        resp.getWriter().write(result.toString());
    }

    private double calculateInsurance(double totalAmount, String insuranceType) {
        switch (insuranceType) {
            case "职工医保":
                return totalAmount * 0.7;
            case "居民医保":
                return totalAmount * 0.5;
            case "新农合":
                return totalAmount * 0.4;
            default:
                return 0;
        }
    }

    private String createOrUpdatePaymentWithDetails(Patient patient, Prescription prescription,
                                                    Drug drug, int quantity,
                                                    double totalAmount, double insuranceAmount, double selfAmount) {
        String today = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        // 查找该患者今天是否有未支付的药品费单
        Payment existingPayment = DataStore.payments.stream()
                .filter(p -> p.getPatientId().equals(patient.getPatientId())
                        && p.getExpenseType().equals("药品费")
                        && p.getStatus().equals("未支付")
                        && p.getPaymentDate().equals(today))
                .findFirst()
                .orElse(null);

        // 创建药品明细项
        Payment.PaymentDrugItem drugItem = new Payment.PaymentDrugItem(
                drug.getName(),
                drug.getSpec(),
                quantity,
                drug.getPrice(),
                totalAmount,
                prescription.getId()
        );

        if (existingPayment != null) {
            // 更新现有缴费单
            existingPayment.setTotalAmount(existingPayment.getTotalAmount() + totalAmount);
            existingPayment.setInsuranceAmount(existingPayment.getInsuranceAmount() + insuranceAmount);
            existingPayment.setSelfAmount(existingPayment.getSelfAmount() + selfAmount);
            existingPayment.getPrescriptionIds().add(prescription.getId());
            existingPayment.getDrugItems().add(drugItem);
            return existingPayment.getPaymentNo();
        } else {
            // 创建新的缴费单
            String paymentNo = "F" + System.currentTimeMillis();
            List<String> prescriptionIds = new ArrayList<>();
            prescriptionIds.add(prescription.getId());

            Payment newPayment = new Payment(
                    paymentNo,
                    patient.getPatientId(),
                    patient.getName(),
                    "药品费",
                    totalAmount,
                    insuranceAmount,
                    selfAmount,
                    "未支付",
                    today,
                    prescriptionIds,
                    patient.getInsuranceType()
            );

            // 添加药品明细
            newPayment.getDrugItems().add(drugItem);

            DataStore.payments.add(newPayment);
            return paymentNo;
        }
    }
}