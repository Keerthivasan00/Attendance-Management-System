package com;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.util.*;

/**
 * Servlet implementation class GetStudentLeaveServlet
 */
@WebServlet("/GetStudentLeaveServlet")
public class GetStudentLeaveServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        List<Map<String, Object>> leaveList = new ArrayList<>();

        try (Connection con = Myconnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT ID, Student_id, Email, Status, Fromdate, Todate, Reason FROM student_leave")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getInt("id"));
                map.put("studentid", rs.getString("Student_id"));
                map.put("email", rs.getString("Email"));
                map.put("status", rs.getString("Status"));
                map.put("fromdate", rs.getString("Fromdate"));
                map.put("todate", rs.getString("Todate"));
                map.put("reason", rs.getString("Reason"));
                leaveList.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        String json = new com.google.gson.Gson().toJson(leaveList);
        response.getWriter().write(json);
    }
}
