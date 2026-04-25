import java.sql.*;

public class DeleteDemo {
	public static void main(String[] args) {
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/college","root","vandana");
			Statement stmt = con.createStatement();
			
			stmt.executeUpdate( "delete from student where roll=8");
			System.out.println("Record Deleted Successfully");
			
		}catch(Exception e) {
		
			e.printStackTrace();
		}
	 }
}
