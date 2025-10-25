package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Servlet implementation class GetStaff
 */
@WebServlet("/GetStaff")
public class GetStaff extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetStaff() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 response.setContentType("application/json");
	        response.setCharacterEncoding("UTF-8");

	        JSONArray staffList = new JSONArray();

	        try (Connection con = Myconnection.getConnection();
	             PreparedStatement ps = con.prepareStatement("SELECT * FROM staff_details");
	             ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {
	                JSONObject obj = new JSONObject();
	                obj.put("Staff_ID", rs.getInt("Staff_ID"));
	                obj.put("name", rs.getString("Name"));
	                obj.put("email", rs.getString("Email"));
	                obj.put("gender", rs.getString("Gender"));
	                obj.put("qualification", rs.getString("Qualification"));
	                obj.put("experience", rs.getString("Experience"));
	                obj.put("role", rs.getString("Role"));
	                obj.put("mobile", rs.getString("Mobile_Number"));
	                staffList.put(obj);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
	        }

	        try (PrintWriter out = response.getWriter()) {
	            out.print(staffList.toString());
	        }
	    }
}
