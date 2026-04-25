package com.erp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.erp.util.DBConnection;

public class StudentDAO {

    public static void updateProfile(String email, String course, double cgpa, String phone) {

        try (Connection con = DBConnection.getConnection()) {

            // 🔹 Get user_id
            PreparedStatement ps1 = con.prepareStatement(
                "SELECT user_id FROM users WHERE email=?"
            );
            ps1.setString(1, email);

            ResultSet rs = ps1.executeQuery();

            int userId = 0;
            if (rs.next()) {
                userId = rs.getInt("user_id");
            }

            // 🔹 Check if student already exists
            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM students WHERE user_id=?"
            );
            check.setInt(1, userId);

            ResultSet rs2 = check.executeQuery();

            if (rs2.next()) {

                // 🔹 UPDATE
                PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE students SET course=?, cgpa=?, phone=? WHERE user_id=?"
                );

                ps2.setString(1, course);
                ps2.setDouble(2, cgpa);
                ps2.setString(3, phone);
                ps2.setInt(4, userId);

                ps2.executeUpdate();

            } else {

                // 🔹 INSERT
                PreparedStatement ps3 = con.prepareStatement(
                    "INSERT INTO students(student_id, user_id, course, cgpa, phone) VALUES (?,?,?,?,?)"
                );

                ps3.setInt(1, userId); // using user_id as student_id
                ps3.setInt(2, userId);
                ps3.setString(3, course);
                ps3.setDouble(4, cgpa);
                ps3.setString(5, phone);

                ps3.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}