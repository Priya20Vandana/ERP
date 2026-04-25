package jdbcDemo;
import java.sql.*;

public class PurchaseOrder {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/java_db", "root", "vandana");

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(
                "SELECT company_id, order_date, purchase_amount, status_id FROM purchase_order");

            while(rs.next()) {
            	 System.out.println("Coffee Name: " + rs.getString("cof_name"));
                 System.out.println("Supplier   : " + rs.getString("supplier"));
                 System.out.println("Price      : " + rs.getInt("price"));
                 System.out.println("-----------------------------");
            }

            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}