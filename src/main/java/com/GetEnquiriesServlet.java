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

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Servlet implementation class GetEnquiriesServlet
 */
@WebServlet("/GetEnquiriesServlet")
public class GetEnquiriesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetEnquiriesServlet() {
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

        JSONArray enquiryList = new JSONArray();

        try (Connection con = Myconnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM enquries"); // ✅ correct table name
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                JSONObject obj = new JSONObject();
                obj.put("id", rs.getInt("Enqurie_ID")); // ✅ correct column name
                obj.put("name", rs.getString("Name"));
                obj.put("email", rs.getString("Email"));
                obj.put("mobileNumber", rs.getString("Mobile_Number"));
                obj.put("course", rs.getString("Course"));
                obj.put("message", rs.getString("Message"));
                enquiryList.put(obj);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        try (PrintWriter out = response.getWriter()) {
            out.print(enquiryList.toString());
        }
    }
}
