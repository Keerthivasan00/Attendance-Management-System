package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import com.google.gson.Gson;

@WebServlet("/DashboardStatsServlet")
public class DashboardStatsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        Map<String, Integer> stats = new HashMap<>();

        try (Connection con = Myconnection.getConnection()) {
            // Total Students
            PreparedStatement ps1 = con.prepareStatement("SELECT COUNT(*) FROM student_details");
            ResultSet rs1 = ps1.executeQuery();
            rs1.next();
            stats.put("totalStudents", rs1.getInt(1));

            // Students Present
            PreparedStatement ps2 = con.prepareStatement("SELECT COUNT(*) FROM student_attendance WHERE Status='Present'");
            ResultSet rs2 = ps2.executeQuery();
            rs2.next();
            stats.put("studentsPresent", rs2.getInt(1));

            // Total Staff
            PreparedStatement ps3 = con.prepareStatement("SELECT COUNT(*) FROM staff_details");
            ResultSet rs3 = ps3.executeQuery();
            rs3.next();
            stats.put("totalStaff", rs3.getInt(1));

            // Staff Present
            PreparedStatement ps4 = con.prepareStatement("SELECT COUNT(*) FROM staff_attendance WHERE Status='Present'");
            ResultSet rs4 = ps4.executeQuery();
            rs4.next();
            stats.put("staffPresent", rs4.getInt(1));

            String json = new Gson().toJson(stats);
            response.getWriter().write(json);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("{}");
        }
    }
}
