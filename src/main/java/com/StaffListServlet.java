package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Servlet implementation class StaffListServlet
 */
@WebServlet("/StaffListServlet")
public class StaffListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StaffListServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		 response.setContentType("application/json");
	        PrintWriter out = response.getWriter();

	        JSONArray staffArray = new JSONArray();
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/your_db", "your_user", "your_password");

	            PreparedStatement ps = con.prepareStatement("SELECT * FROM staff");
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                JSONObject obj = new JSONObject();
	                obj.put("Staff_ID", rs.getInt("Staff_ID"));
	                obj.put("name", rs.getString("name"));
	                obj.put("email", rs.getString("email"));
	                obj.put("gender", rs.getString("gender"));
	                obj.put("qualification", rs.getString("qualification"));
	                obj.put("experience", rs.getString("experience"));
	                obj.put("role", rs.getString("role"));
	                obj.put("mobile", rs.getString("mobile"));
	                staffArray.put(obj);
	            }
	            rs.close();
	            ps.close();
	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        out.print(staffArray.toString());
	        out.flush();
	    }
	
}
