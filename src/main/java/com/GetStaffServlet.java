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
 * Servlet implementation class GetStaffServlet
 */
@WebServlet("/GetStaffServlet")
public class GetStaffServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetStaffServlet() {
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

        String staffId = request.getParameter("id");
        System.out.println(staffId);

        try (Connection con = Myconnection.getConnection()) {
            List<Staff> staffList = new ArrayList<>();
            PreparedStatement ps;

            if (staffId != null && !staffId.isEmpty()) {
                ps = con.prepareStatement("SELECT * FROM staff_details WHERE Staff_ID=?");
                ps.setString(1, staffId);
            } else {
                ps = con.prepareStatement("SELECT * FROM staff_details");
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Staff staff = new Staff();
                staff.setStaff_ID(rs.getString("Staff_ID"));
                staff.setName(rs.getString("Name"));
                staff.setEmail(rs.getString("Email"));
                staff.setPassword(rs.getString("Password"));
                staff.setQualification(rs.getString("Qualification"));
                staff.setExperience(rs.getString("Experience"));
                staff.setRole(rs.getString("Role"));
                staff.setMobile(rs.getString("Mobile_Number"));
                staff.setGender(rs.getString("Gender"));
                staffList.add(staff);
            }

            Gson gson = new Gson();
            if (staffId != null && !staffId.isEmpty()) {
                response.getWriter().write(staffList.isEmpty() ? "{}" : gson.toJson(staffList.get(0)));
            } else {
                response.getWriter().write(gson.toJson(staffList));
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write(staffId != null && !staffId.isEmpty() ? "{}" : "[]");
        }
    }	

}
