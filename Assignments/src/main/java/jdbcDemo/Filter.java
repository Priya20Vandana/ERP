package jdbcDemo;

import java.sql.*;

public class Filter {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/java_db", "root", "vandana");

            // PreparedStatement with condition
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM coffee WHERE supplier=?");

            ps.setString(1, "Acme, Inc");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                System.out.println(
                    rs.getString("cof_name") + " " +
                    rs.getString("supplier") + " " +
                    rs.getInt("price")
                );
            }

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}