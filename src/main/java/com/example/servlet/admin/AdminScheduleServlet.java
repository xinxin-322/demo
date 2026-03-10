package com.example.servlet.admin;

import com.example.Schedule;
import com.example.DataStore;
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

@WebServlet("/api/admin/schedules")
public class AdminScheduleServlet extends HttpServlet {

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

        JsonArray array = new JsonArray();
        for (Schedule s : schedules) {
            JsonObject jo = new Gson().toJsonTree(s).getAsJsonObject();
            array.add(jo);
        }

        resp.getWriter().write(array.toString());
    }
}