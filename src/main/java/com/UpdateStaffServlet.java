package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import org.json.JSONObject;

import com.google.gson.Gson;

/**
 * Servlet implementation class UpdateStaffServlet
 */
@WebServlet("/UpdateStaffServlet")
public class UpdateStaffServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateStaffServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// Read JSON from request
        StringBuilder sb = new StringBuilder();
        String line;
        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }

        try {
        	JSONObject json = new JSONObject(sb.toString());

        	String idStr = json.optString("id");
        	if (idStr == null || idStr.isEmpty() || "undefined".equals(idStr)) {
        	    response.getWriter().write("fail");
        	    return; // no valid ID
        	}
        	int id = Integer.parseInt(idStr);

        	String name = json.getString("name");
        	String email = json.getString("email");
        	String password = json.getString("password");
        	String qualification = json.getString("qualification");
        	String experience = json.getString("experience");
        	String role = json.getString("role");
        	String mobile = json.getString("mobile");
        	String gender = json.getString("gender");

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/institute_management", "root", "");

            String sql = "UPDATE staff_details SET Name=?, Email=?, Gender=?, Qualification=?, Experience=?, Role=?, Mobile_Number=?, Password=? WHERE Staff_ID=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, gender);
            ps.setString(4, qualification);
            ps.setString(5, experience);
            ps.setString(6, role);
            ps.setString(7, mobile);
            ps.setString(8, password);
            ps.setInt(9, id);

            int rows = ps.executeUpdate();
            System.out.println("Rows updated: " + rows);  // debug

            response.setContentType("text/plain");
            response.setCharacterEncoding("UTF-8");
            if (rows > 0) {
                response.getWriter().write("success");
            } else {
                response.getWriter().write("fail");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("fail");
        }
	}
}
