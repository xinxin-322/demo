package com.example.servlet.admin;

import com.example.Drug;
import com.example.DataStore;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/api/admin/drugs/*")
public class AdminDrugServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 设置请求和响应的编码
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        BufferedReader reader = req.getReader();
        JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

        String drugId = "DR" + System.currentTimeMillis();
        String name = json.get("name").getAsString();
        String spec = json.get("spec").getAsString();

        // 获取价格参数，如果没有提供则默认为0
        double price = json.has("price") ? json.get("price").getAsDouble() : 0.0;

        int stock = json.get("stock").getAsInt();
        int warning = json.get("warning").getAsInt();
        String supplier = json.get("supplier").getAsString();

        // 使用7个参数的构造方法，包含价格
        Drug drug = new Drug(drugId, name, spec, price, stock, warning, supplier);
        DataStore.drugs.add(drug);

        JsonObject result = new JsonObject();
        result.addProperty("success", true);
        result.addProperty("message", "药品添加成功");
        result.addProperty("drugId", drugId);
        resp.getWriter().write(result.toString());
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"缺少药品ID\"}");
            return;
        }
        String drugId = pathInfo.substring(1);

        BufferedReader reader = req.getReader();
        JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

        Drug drug = DataStore.drugs.stream()
                .filter(d -> d.getDrugId().equals(drugId))
                .findFirst().orElse(null);
        if (drug == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"药品不存在\"}");
            return;
        }

        // 更新字段
        if (json.has("name")) drug.setName(json.get("name").getAsString());
        if (json.has("spec")) drug.setSpec(json.get("spec").getAsString());
        if (json.has("price")) drug.setPrice(json.get("price").getAsDouble());
        if (json.has("stock")) drug.setStock(json.get("stock").getAsInt());
        if (json.has("warning")) drug.setWarning(json.get("warning").getAsInt());
        if (json.has("supplier")) drug.setSupplier(json.get("supplier").getAsString());

        JsonObject result = new JsonObject();
        result.addProperty("success", true);
        result.addProperty("message", "药品更新成功");
        resp.getWriter().write(result.toString());
    }
}