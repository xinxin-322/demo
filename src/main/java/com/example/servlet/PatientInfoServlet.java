package com.example.servlet;

import com.example.Patient;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/patient/info")  // 这行很重要！定义了访问路径
public class PatientInfoServlet extends HttpServlet {

    // 模拟数据 - 返回一个患者对象
    private Patient getMockPatient() {
        return new Patient(
                "P-10293847",    // patientId
                "张明伟",          // name
                70,               // age
                "男",              // gender
                "139****2210",    // phone
                "职工医保",         // insuranceType
                "青霉素过敏"        // allergyInfo
        );
    }

    // 处理GET请求：当浏览器访问这个地址时，会执行这个方法
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1. 设置响应类型为JSON
        resp.setContentType("application/json;charset=UTF-8");

        // 2. 获取模拟数据
        Patient patient = getMockPatient();

        // 3. 使用Gson将Java对象转换为JSON字符串
        Gson gson = new Gson();
        String json = gson.toJson(patient);

        // 4. 将JSON写入响应
        resp.getWriter().write(json);

        // 输出到控制台，方便调试
        System.out.println("PatientInfoServlet 被访问了，返回数据：" + json);
    }
}