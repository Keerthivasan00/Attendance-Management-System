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
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;

/**
 * Servlet implementation class GetStudentServlet
 */
@WebServlet("/GetStudentServlet")
public class GetStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetStudentServlet() {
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

	        String studentId = request.getParameter("id");
	        
	        try (Connection con = Myconnection.getConnection()) {
	            List<Student> students = new ArrayList<>();
	            PreparedStatement ps;

	            if (studentId != null && !studentId.isEmpty()) {
	                // Fetch single student by ID
	                ps = con.prepareStatement("SELECT * FROM student_details WHERE Roll_No = ?");
	                ps.setString(1, studentId);
	            } else {
	                // Fetch all students
	                ps = con.prepareStatement("SELECT * FROM student_details");
	            }

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	            	
	                Student student = new Student();
	                student.setRoll_No(rs.getString("Roll_No"));
	                student.setName(rs.getString("Name"));
	                student.setEmail(rs.getString("Email"));
	                student.setPassword(rs.getString("Password"));
	                student.setCourse(rs.getString("Course"));
	                student.setQualification(rs.getString("Qualification"));
	                student.setAge(rs.getString("Age"));
	                student.setRole(rs.getString("Role"));
	                student.setMobile(rs.getString("Mobile_Number"));
	                students.add(student);
	            }

	            Gson gson = new Gson();
	            if (studentId != null && !studentId.isEmpty()) {
	                // return single student as JSON object
	                if (!students.isEmpty()) {
	                    response.getWriter().write(gson.toJson(students.get(0)));
	                } else {
	                    response.getWriter().write("{}");
	                }
	            } else {
	                // return all students as JSON array
	                response.getWriter().write(gson.toJson(students));
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            if (studentId != null && !studentId.isEmpty()) {
	                response.getWriter().write("{}");
	            } else {
	                response.getWriter().write("[]");
	            }
	        }
	    }

}
