package com.example.servlet.common;

import com.example.Patient;
import com.example.DataStore;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/api/patients")
public class PatientListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");

        String query = req.getParameter("query");
        List<Patient> patients = DataStore.patients;

        if (query != null && !query.isEmpty()) {
            patients = patients.stream()
                    .filter(p -> p.getPatientId().contains(query) || p.getName().contains(query))
                    .collect(Collectors.toList());
        }

        resp.getWriter().write(new Gson().toJson(patients));
    }
}