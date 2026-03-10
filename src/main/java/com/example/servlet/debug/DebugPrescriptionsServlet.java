package com.example.servlet.debug;

import com.example.Prescription;
import com.example.DataStore;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/debug/prescriptions")
public class DebugPrescriptionsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        List<Prescription> all = DataStore.prescriptions;
        resp.getWriter().write(new Gson().toJson(all));
    }
}