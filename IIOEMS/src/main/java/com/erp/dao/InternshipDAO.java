package com.erp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.erp.util.DBConnection;

public class InternshipDAO {

    // 🔹 ADMIN: Add Internship
    public static boolean addInternship(int companyId, String role, double stipend, String deadline) {

        boolean status = false;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                "INSERT INTO internships(company_id, role, stipend, deadline) VALUES (?,?,?,?)")) {

            ps.setInt(1, companyId);
            ps.setString(2, role);
            ps.setDouble(3, stipend);
            ps.setString(4, deadline);

            int rows = ps.executeUpdate();

            if (rows > 0) {
				status = true;
			}

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // 🔹 STUDENT: View internships based on CGPA
    public static List<Map<String, Object>> getInternships(double cgpa) {

        List<Map<String, Object>> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT i.internship_id, i.role, i.stipend, c.company_name, c.eligibility_cgpa " +
                         "FROM internships i " +
                         "JOIN companies c ON i.company_id=c.company_id " +
                         "WHERE c.eligibility_cgpa <= ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, cgpa);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("internship_id"));
                map.put("company", rs.getString("company_name"));
                map.put("role", rs.getString("role"));
                map.put("stipend", rs.getDouble("stipend"));
                map.put("cgpa", rs.getDouble("eligibility_cgpa"));

                list.add(map);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}