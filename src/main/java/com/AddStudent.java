package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Servlet implementation class AddStudent
 */
@WebServlet("/AddStudent")
public class AddStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddStudent() {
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
		doGet(request, response);
		String ro=request.getParameter("role");
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String pass=request.getParameter("password");
		String age=request.getParameter("age");
		String quli=request.getParameter("qualification");
		String course=request.getParameter("course");
		String mobile=request.getParameter("mobile");
		int userID=-1;
		
		PreparedStatement ps,ps_1;
		ResultSet rs;
		String query1="insert into login (Name,Role,Email,Password)values(?,?,?,?)";
		String query2="insert into student_details (ID,Name,Email,Age,Mobile_Number,Course,Qualification,Password,Role)values(?,?,?,?,?,?,?,?,?)";
		try {
			ps=Myconnection.getConnection().prepareStatement(query1,Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, name);
			ps.setString(2, ro);
			ps.setString(3, email);
			ps.setString(4, pass);
			int row_1 =ps.executeUpdate();
			if(row_1> 0 ) {
				rs=ps.getGeneratedKeys();
				if(rs.next()) {
					userID=rs.getInt(1);
				}
			}
			ps_1=Myconnection.getConnection().prepareStatement(query2);
			ps_1.setInt(1,userID);
			ps_1.setString(2, name);
			ps_1.setString(3, email);
			ps_1.setString(4, age);
			ps_1.setString(5, mobile);
			ps_1.setString(6,course);
			ps_1.setString(7, quli);
			ps_1.setString(8, pass);
			ps_1.setString(9, ro);
			int row_2 = ps_1.executeUpdate();
			if(row_1 > 0 && row_2 >0) {
				response.sendRedirect("AdminStudent.html?msg=success");
			}
			else {
				response.sendRedirect("AdminStudent.html?msg=fail");
			}
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}

}
