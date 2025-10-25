package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class Login
 */
@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
        String username = (String) request.getSession().getAttribute("username");
        if (username == null) username = "";

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("{\"username\":\"" + username + "\"}");

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		String email = request.getParameter("email");
        String pass = request.getParameter("password");
//        String userEmail="";

        String query = "SELECT * FROM login WHERE Email=? AND Password=?";
        try (PreparedStatement ps = Myconnection.getConnection().prepareStatement(query)) {
            ps.setString(1, email);
            ps.setString(2, pass);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String role = rs.getString("Role");
                    String name = rs.getString("Name");
                    request.getSession().setAttribute("username", name);
                    request.getSession().setAttribute("Email", rs.getString("Email")); 
                    request.getSession().setAttribute("role", role);
                    if ("Admin".equalsIgnoreCase(role)) {
                    	response.sendRedirect("AdminDashboard.html");
                    } else if ("student".equalsIgnoreCase(role)) {
                        response.sendRedirect("StudentDashboard.html");
                    } else if ("staff".equalsIgnoreCase(role)) {
                    	HttpSession session = request.getSession();
                        response.sendRedirect("StaffDashboard.html");
                    } else {
                        response.sendRedirect("Login.html?msg=error");
                    }
                } else {
                    // no match
                    response.sendRedirect("Login.html?msg=error");
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            response.sendRedirect("Login.html?msg=error");
        }
    }
}