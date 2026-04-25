import java.sql.*;
public class CountDemo {
	public static void main(String[] args) {
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/college","root","vandana");
			Statement stmt = con.createStatement();
			
			ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM student");

			while(rs.next()) {
			    System.out.println("Total Records: " + rs.getInt(1));
			}
			
			ResultSet rs1 = stmt.executeQuery("SELECT name FROM student");

			while(rs1.next()) {
			    System.out.println(rs1.getString(1));
			}
			
			ResultSet rs2 = stmt.executeQuery(
				    "SELECT * FROM student ORDER BY name ASC");

			while(rs2.next()) {
				 System.out.println( rs2.getString(2));
				}
			
		}catch(Exception e) {
		
			e.printStackTrace();
		}
	 }
}
