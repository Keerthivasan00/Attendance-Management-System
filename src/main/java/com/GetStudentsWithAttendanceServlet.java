package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;

/**
 * Servlet implementation class GetStudentsWithAttendanceServlet
 */
@WebServlet("/GetStudentsWithAttendanceServlet")
public class GetStudentsWithAttendanceServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetStudentsWithAttendanceServlet() {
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
        try (Connection con = Myconnection.getConnection()) {
            String sql = "SELECT s.Roll_No, s.Name, s.Course, s.Age, a.Status " +
                         "FROM student_details s " +
                         "LEFT JOIN student_attendance a ON s.Email = a.email";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            List<Object> list = new ArrayList<>();
            while (rs.next()) {
                StudentAttendance st = new StudentAttendance();
                st.setRollNo(rs.getString("Roll_No"));
                st.setName(rs.getString("Name"));
                st.setCourse(rs.getString("Course"));
                st.setAge(rs.getString("Age"));
                st.setStatus(rs.getString("Status"));
                list.add(st);
            }

            String json = new Gson().toJson(list);
            response.getWriter().write(json);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("[]");
        }
    }

    static class StudentAttendance {
        private String rollNo, name, course, age, status;
        public void setRollNo(String rollNo) {this.rollNo = rollNo;}
        public void setName(String name) {this.name = name;}
        public void setCourse(String course) {this.course = course;}
        public void setAge(String age) {this.age = age;}
        public void setStatus(String status) {this.status = status;}
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
