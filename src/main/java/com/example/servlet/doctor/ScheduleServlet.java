package com.example.servlet.doctor;

import com.example.Schedule;
import com.example.DataStore;
import com.example.Doctor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/api/schedules")
public class ScheduleServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");

        String date = req.getParameter("date");
        if (date == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"缺少日期参数\"}");
            return;
        }

        List<Schedule> schedules = DataStore.schedules.stream()
                .filter(s -> s.getWorkDate().equals(date))
                .collect(Collectors.toList());

        List<JsonObject> result = schedules.stream().map(s -> {
            JsonObject jo = new Gson().toJsonTree(s).getAsJsonObject();
            String doctorName = DataStore.doctors.stream()
                    .filter(d -> d.getDoctorId().equals(s.getDoctorId()))
                    .findFirst().map(Doctor::getName).orElse("未知");
            jo.addProperty("doctorName", doctorName);
            jo.addProperty("dept", s.getDept());
            return jo;
        }).collect(Collectors.toList());

        resp.getWriter().write(new Gson().toJson(result));
    }
}