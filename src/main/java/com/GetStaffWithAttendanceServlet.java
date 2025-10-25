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
 * Servlet implementation class GetStaffWithAttendanceServlet
 */
@WebServlet("/GetStaffWithAttendanceServlet")
public class GetStaffWithAttendanceServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetStaffWithAttendanceServlet() {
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
            String sql = "SELECT s.Staff_ID, s.Name, s.Qualification, s.Email, a.Status " +
                         "FROM staff_details s " +
                         "LEFT JOIN staff_attendance a ON s.Email = a.Email";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            List<Object> list = new ArrayList<>();
            while (rs.next()) {
                StaffAttendance st = new StaffAttendance();
                st.setStaffId(rs.getString("Staff_id"));
                st.setName(rs.getString("Name"));
                st.setDepartment(rs.getString("Qualification"));
                st.setEmail(rs.getString("Email"));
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

    static class StaffAttendance {
        private String staffId, name, department, Email, status;
        public void setStaffId(String staffId) {this.staffId = staffId;}
        public void setName(String name) {this.name = name;}
        public void setDepartment(String department) {this.department = department;}
        public void setEmail(String Email) {this.Email = Email;}
        public void setStatus(String status) {this.status = status;}
    }
}
