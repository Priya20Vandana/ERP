package com.erp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.erp.util.DBConnection;

public class ApplicationDAO {

    public static List<Map<String, Object>> getApplications(String email) {

        List<Map<String, Object>> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT a.status, i.role, c.company_name " +
                         "FROM applications a " +
                         "JOIN internships i ON a.internship_id=i.internship_id " +
                         "JOIN companies c ON i.company_id=c.company_id " +
                         "JOIN students s ON a.student_id=s.student_id " +
                         "JOIN users u ON s.user_id=u.user_id " +
                         "WHERE u.email=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();

                map.put("company", rs.getString("company_name"));
                map.put("role", rs.getString("role"));
                map.put("status", rs.getString("status"));

                list.add(map);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}