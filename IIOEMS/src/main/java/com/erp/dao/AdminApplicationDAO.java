package com.erp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.erp.util.DBConnection;

public class AdminApplicationDAO {

    public static List<Map<String, Object>> getAllApplications() {

        List<Map<String, Object>> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT a.application_id, a.status, u.name, c.company_name, i.role " +
                         "FROM applications a " +
                         "JOIN students s ON a.student_id=s.student_id " +
                         "JOIN users u ON s.user_id=u.user_id " +
                         "JOIN internships i ON a.internship_id=i.internship_id " +
                         "JOIN companies c ON i.company_id=c.company_id";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("application_id"));
                map.put("name", rs.getString("name"));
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