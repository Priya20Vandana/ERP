package com.erp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.erp.util.DBConnection;

public class ReportDAO {

    // Report 1: Selected students per company
    public static List<Map<String, Object>> getSelectedStudents() {

        List<Map<String, Object>> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT c.company_name, u.name " +
                         "FROM applications a " +
                         "JOIN students s ON a.student_id=s.student_id " +
                         "JOIN users u ON s.user_id=u.user_id " +
                         "JOIN internships i ON a.internship_id=i.internship_id " +
                         "JOIN companies c ON i.company_id=c.company_id " +
                         "WHERE a.status='SELECTED'";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("company", rs.getString("company_name"));
                map.put("student", rs.getString("name"));
                list.add(map);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Report 2: Internship-wise application count
    public static List<Map<String, Object>> getApplicationCount() {

        List<Map<String, Object>> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT i.role, COUNT(a.application_id) AS total " +
                         "FROM internships i " +
                         "LEFT JOIN applications a ON i.internship_id=a.internship_id " +
                         "GROUP BY i.role";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("role", rs.getString("role"));
                map.put("count", rs.getInt("total"));
                list.add(map);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}