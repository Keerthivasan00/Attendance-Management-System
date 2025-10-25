package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.util.List;
import java.util.*;

/**
 * Servlet implementation class GetStaffLeaveServlet
 */
@WebServlet("/GetStaffLeaveServlet")
public class GetStaffLeaveServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        List<Map<String, Object>> leaveList = new ArrayList<>();

        try (Connection con = Myconnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT id, staff_id, email, status, fromdate, todate, reason FROM staff_leave")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getInt("id"));
                map.put("staff_id", rs.getString("staff_id"));
                map.put("email", rs.getString("email"));
                map.put("status", rs.getString("status"));
                map.put("fromdate", rs.getString("fromdate"));
                map.put("todate", rs.getString("todate"));
                map.put("reason", rs.getString("reason"));
                leaveList.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        String json = new com.google.gson.Gson().toJson(leaveList);
        response.getWriter().write(json);
    }
}
