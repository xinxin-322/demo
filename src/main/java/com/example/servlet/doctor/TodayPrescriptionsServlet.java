package com.example.servlet.doctor;

import com.example.Prescription;
import com.example.DataStore;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/api/doctor/today-prescriptions")
public class TodayPrescriptionsServlet extends HttpServlet {

    private static final String CURRENT_DOCTOR_ID = "D101";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");

        String today = LocalDate.now().toString();

        List<Prescription> todayList = DataStore.prescriptions.stream()
                .filter(p -> p.getDoctorId().equals(CURRENT_DOCTOR_ID)
                        && p.getPrescribeTime().startsWith(today))
                .collect(Collectors.toList());

        resp.getWriter().write(new Gson().toJson(todayList));
    }
}