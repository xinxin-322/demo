package com.example.servlet;

import com.example.Doctor;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet("/api/doctors")
public class DoctorListServlet extends HttpServlet {

    // 模拟所有医生数据
    private List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();

        doctors.add(new Doctor(
                "D101", "李敏", "主任医师", "心内科", "心内科", 5,
                Arrays.asList("09:00", "09:30", "10:00")
        ));

        doctors.add(new Doctor(
                "D102", "王珍", "主任医师", "消化内科", "内科", 2,
                Arrays.asList("08:30", "09:00", "11:00")
        ));

        doctors.add(new Doctor(
                "D103", "张立", "主治医师", "骨科", "外科", 8,
                Arrays.asList("14:00", "14:30", "15:00")
        ));

        doctors.add(new Doctor(
                "D104", "赵雨", "医师", "儿科", "儿科", 0,
                Arrays.asList("09:30", "10:00")
        ));

        return doctors;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        // 设置响应类型
        resp.setContentType("application/json;charset=UTF-8");

        // 获取前端传来的筛选参数
        String dept = req.getParameter("dept");      // 科室筛选
        String title = req.getParameter("title");    // 职称筛选

        // 获取所有医生
        List<Doctor> allDoctors = getAllDoctors();
        List<Doctor> filteredDoctors = new ArrayList<>();

        // 简单的筛选逻辑
        for (Doctor doc : allDoctors) {
            boolean match = true;

            // 如果指定了科室且不是"all"，进行筛选
            if (dept != null && !dept.equals("all") && !doc.getDepartment().equals(dept)) {
                match = false;
            }

            // 如果指定了职称且不是"all"，进行筛选
            if (title != null && !title.equals("all") && !doc.getTitle().equals(title)) {
                match = false;
            }

            if (match) {
                filteredDoctors.add(doc);
            }
        }

        // 转换为JSON并返回
        Gson gson = new Gson();
        String json = gson.toJson(filteredDoctors);
        resp.getWriter().write(json);

        System.out.println("DoctorListServlet 被访问了，返回 " + filteredDoctors.size() + " 个医生");
    }
}