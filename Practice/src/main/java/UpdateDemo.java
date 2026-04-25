import java.sql.*;


public class UpdateDemo {
	public static void main(String[] args) {
	try {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/college","root","vandana");
		Statement stmt = con.createStatement();
		
		stmt.executeUpdate("update student set name= 'Ravi' where roll= 1");
		System.out.println("Record Updated Successfully");
	}catch(Exception e)
	{
		e.printStackTrace();
	}
 }
}