package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.google.gson.Gson;

/**
 * Servlet implementation class UpdateStudentServlet
 */
@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateStudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try (BufferedReader reader = request.getReader()) {
            Gson gson = new Gson();
            Student student = gson.fromJson(reader, Student.class);

            try (Connection con = Myconnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(
                     "UPDATE student_details SET Name=?, Email=?,  Age=?, Mobile_Number=?, Course=?, Qualification=?,Password=?, Role=? WHERE Roll_No=?")) {

                ps.setString(1, student.getName());
                ps.setString(2, student.getEmail());
                ps.setString(3, student.getAge());
                ps.setString(4, student.getMobile());
                ps.setString(5, student.getCourse());
                ps.setString(6, student.getQualification());
                ps.setString(7, student.getPassword());
                ps.setString(8, student.getRole());
                ps.setString(9, student.getRoll_No());

                int updated = ps.executeUpdate();
                if (updated > 0) {
                    response.setStatus(HttpServletResponse.SC_OK);
                } else {
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
	

}
