package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 * Servlet implementation class ApplyLeaveServlet
 */
@WebServlet("/ApplyLeaveServlet")
@MultipartConfig
public class ApplyLeaveServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ApplyLeaveServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String fromDate = request.getParameter("fromDate");
        String toDate = request.getParameter("toDate");
        String reason = request.getParameter("reason");
        HttpSession session = request.getSession();
        // Assume staff email from session:
        String staffEmail = (String) request.getSession().getAttribute("Email");
        String Staffid = (String) session.getAttribute("id");
        String Stid=(String) session.getAttribute("studentid");
        String role=(String) session.getAttribute("role");
        
        if(role.equalsIgnoreCase("Staff")) {
            try (Connection con = Myconnection.getConnection()) {
                String sql = "INSERT INTO staff_leave (Staff_id,Email, FromDate, ToDate, Reason) VALUES (?, ?, ?, ?,?)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                	ps.setString(1, Staffid);
                    ps.setString(2, staffEmail);
                    ps.setString(3, fromDate);
                    ps.setString(4, toDate);
                    ps.setString(5, reason);

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        response.getWriter().write("✅ Leave applied successfully");
                    } else {
                        response.getWriter().write("❌ Failed to apply leave");
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                response.getWriter().write("❌ Error: " + ex.getMessage());
            }  
        }
        else if(role.equalsIgnoreCase("Student")) {
            try (Connection con = Myconnection.getConnection()) {
                String sql = "INSERT INTO student_leave (Student_id,Email, FromDate, ToDate, Reason) VALUES (?, ?, ?, ?,?)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                	ps.setString(1, Stid);
                    ps.setString(2, staffEmail);
                    ps.setString(3, fromDate);
                    ps.setString(4, toDate);
                    ps.setString(5, reason);

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        response.getWriter().write("✅ Leave applied successfully");
                    } else {
                        response.getWriter().write("❌ Failed to apply leave");
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                response.getWriter().write("❌ Error: " + ex.getMessage());
            }
        }
    }
}
