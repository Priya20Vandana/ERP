package com.erp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.erp.util.DBConnection;

public class CompanyDAO {

    public static void addCompany(String name, String location, double cgpa) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO companies(company_name, location, eligibility_cgpa) VALUES (?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, location);
            ps.setDouble(3, cgpa);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}