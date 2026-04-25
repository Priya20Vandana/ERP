package jdbcDemo;

import java.sql.*;

public class Coffee {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/java_db", "root", "vandana");

            // PreparedStatement query
            PreparedStatement ps = con.prepareStatement(
                "UPDATE coffees SET sales=? WHERE cof_name=?");

            // Set values
            ps.setInt(1, 500);          // sales
            ps.setString(2, "Latte");   // coffee name

            int rows = ps.executeUpdate();

            System.out.println("Rows updated: " + rows);

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}