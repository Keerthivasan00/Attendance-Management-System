package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.json.JSONObject;

/**
 * Servlet implementation class AddStaff
 */
@WebServlet("/AddStaff")
public class AddStaff extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddStaff() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 response.setContentType("application/json");
	        response.setCharacterEncoding("UTF-8");
	        
	        StringBuilder sb = new StringBuilder();
	        String line;
	        
	        try {
	            // Read JSON data from request
	            BufferedReader reader = request.getReader();
	            while ((line = reader.readLine()) != null) {
	                sb.append(line);
	            }
	            
	            JSONObject json = new JSONObject(sb.toString());
	            
	            String name = json.getString("name");
	            String email = json.getString("email");
	            String gender = json.getString("gender");
	            String qualification = json.getString("qualification");
	            String exp = json.getString("experience");
	            String role = json.getString("role");
	            String mobile = json.getString("mobile");
	            String pass = json.getString("password");
	            
	            int userID = -1;
	            PreparedStatement ps, ps_1;
	            ResultSet rs;
	            String query1 = "INSERT INTO login (Name, Role, Email, Password) VALUES (?, ?, ?, ?)";
	            String query2 = "INSERT INTO staff_details (ID, Name, Email, Gender, Qualification, Experience, Role, Mobile_Number, Password) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
	            
	            try {
	                ps = Myconnection.getConnection().prepareStatement(query1, Statement.RETURN_GENERATED_KEYS);
	                ps.setString(1, name);
	                ps.setString(2, role);
	                ps.setString(3, email);
	                ps.setString(4, pass);
	                
	                int row_1 = ps.executeUpdate();
	                if (row_1 > 0) {
	                    rs = ps.getGeneratedKeys();
	                    if (rs.next()) {
	                        userID = rs.getInt(1);
	                    }
	                }
	                
	                ps_1 = Myconnection.getConnection().prepareStatement(query2);
	                ps_1.setInt(1, userID);
	                ps_1.setString(2, name);
	                ps_1.setString(3, email);
	                ps_1.setString(4, gender);
	                ps_1.setString(5, qualification);
	                ps_1.setString(6, exp);
	                ps_1.setString(7, role);
	                ps_1.setString(8, mobile);
	                ps_1.setString(9, pass);
	                
	                int row_2 = ps_1.executeUpdate();
	                
	                JSONObject result = new JSONObject();
	                if (row_1 > 0 && row_2 > 0) {
	                    result.put("status", "success");
	                    result.put("message", "Staff added successfully");
	                    response.setStatus(HttpServletResponse.SC_OK);
	                } else {
	                    result.put("status", "fail");
	                    result.put("message", "Failed to add staff");
	                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
	                }
	                
	                response.getWriter().write(result.toString());
	                
	            } catch (Exception ex) {
	                ex.printStackTrace();
	                JSONObject error = new JSONObject();
	                error.put("status", "error");
	                error.put("message", "Database error: " + ex.getMessage());
	                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
	                response.getWriter().write(error.toString());
	            }
	            
	        } catch (Exception e) {
	            e.printStackTrace();
	            JSONObject error = new JSONObject();
	            error.put("status", "error");
	            error.put("message", "Invalid request data: " + e.getMessage());
	            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	            response.getWriter().write(error.toString());
	        }
	    }

}
