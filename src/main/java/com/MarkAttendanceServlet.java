package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 * Servlet implementation class MarkAttendanceServlet
 */
@WebServlet("/MarkAttendanceServlet")
public class MarkAttendanceServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MarkAttendanceServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String date = request.getParameter("date");
        String status = request.getParameter("status");
        String latitude = request.getParameter("latitude");
        String longitude = request.getParameter("longitude");
        
        // Get student email or ID from session
        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("Email");
        String role = (String)session.getAttribute("role");
        
        if(role.equalsIgnoreCase("Student")) {
        	System.out.println("student call");
        	try (Connection con = Myconnection.getConnection()) {
                String sql = "INSERT INTO student_attendance (email, date, status, latitude, longitude) VALUES (?,?,?,?,?)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, email);
                    ps.setString(2, date);
                    ps.setString(3, status);
                    ps.setString(4, latitude);
                    ps.setString(5, longitude);
                    int row = ps.executeUpdate();
                    if (row > 0) {
                        response.getWriter().write("Attendance saved: " + status);
                    } else {
                        response.getWriter().write("Failed to save attendance");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.getWriter().write("Error: " + e.getMessage());
            }
        }
        else if(role.equalsIgnoreCase("Staff")) {
        	System.out.println("staff call");
        	try (Connection con = Myconnection.getConnection()) {
                String sql = "INSERT INTO staff_attendance (email, date, status, latitude, longitude) VALUES (?,?,?,?,?)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, email);
                    ps.setString(2, date);
                    ps.setString(3, status);
                    ps.setString(4, latitude);
                    ps.setString(5, longitude);
                    int row = ps.executeUpdate();
                    if (row > 0) {
                        response.getWriter().write("Attendance saved: " + status);
                    } else {
                        response.getWriter().write("Failed to save attendance");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.getWriter().write("Error: " + e.getMessage());
            }
        }
        }
        
     }
        
