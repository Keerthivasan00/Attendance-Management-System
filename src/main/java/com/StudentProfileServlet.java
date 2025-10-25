package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.json.JSONObject;

/**
 * Servlet implementation class StudentProfileServlet
 */
@WebServlet("/StudentProfileServlet")
public class StudentProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		String email = (session != null) ? (String) session.getAttribute("Email") : null;
        response.setContentType("application/json");
        JSONObject json = new JSONObject();
        if (email != null) {
            try (Connection con = Myconnection.getConnection()) {
                String sql = "SELECT Name, Roll_No,Course, Email, Mobile_Number FROM student_details WHERE Email=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, email);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
	            	request.getSession().setAttribute("studentid",rs.getString("Roll_No"));
                    json.put("name", rs.getString("Name"));
                    json.put("course", rs.getString("Course"));
                    json.put("email", rs.getString("Email"));
                    json.put("mobile", rs.getString("Mobile_Number"));
                } else {
                    json.put("error", "Student not found");
                }
            } catch (Exception e) {
                e.printStackTrace();
                json.put("error", e.getMessage());
            }
        } else {
            json.put("error", "Not logged in");
        }

        PrintWriter out = response.getWriter();
        out.print(json.toString());
        out.flush();
    }
}

