package com;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.PreparedStatement;
import jakarta.servlet.RequestDispatcher;

/**
 * Servlet implementation class index
 */
@WebServlet("/index")
public class index extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. +
     */
    public index() {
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
		doGet(request, response);
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String course=request.getParameter("course");
		String message=request.getParameter("message");
		String mobile=request.getParameter("mobile");
		
		
		PreparedStatement ps;
		String query="insert into enquries (Name,Email,Mobile_Number,Course,Message) values(?,?,?,?,?)";
		try {
			ps=Myconnection.getConnection().prepareStatement(query);
			ps.setString(1,name);
			ps.setString(2, email);
			ps.setString(3, mobile);
			ps.setString(4, course);
			ps.setString(5, message);
			int row= ps.executeUpdate();
			if(row>0) {
				response.sendRedirect("contact.html?msg=success");
			}
		}catch(Exception ex) {
			System.out.println(ex);
		}
	}

}
