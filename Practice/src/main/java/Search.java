import java.sql.*;
import java.util.*;

public class Search {
    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "vandana"
            );

            Statement stmt = con.createStatement();

            System.out.println("Enter Roll:");
            int roll = sc.nextInt();

            ResultSet rs = stmt.executeQuery(
                "SELECT * FROM student WHERE roll=" + roll
            );

            if (!rs.next()) {
                System.out.println("No record found");
            } else {
                do {
                    System.out.println(rs.getInt(1) + " - " + rs.getString(2));
                } while (rs.next());
            }

            sc.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}