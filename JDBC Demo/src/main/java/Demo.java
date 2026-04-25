import java.sql.*;
import java.util.*;

public class Demo {
	public static void main(String[] args) {
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/college","root","vandana");
			Statement stmt = con.createStatement();
			
			Scanner sc = new Scanner(System.in);

			System.out.println("Enter Roll:");
			int roll = sc.nextInt();

			System.out.println("Enter Name:");
			String name = sc.nextLine();
			
			System.out.println("Enter Dept:");
			String dept = sc.nextLine();
			
			System.out.println("Enter marks:");
			int marks = sc.nextInt();
			
			 stmt.executeUpdate("insert into student values("+roll+",'"+name+"', '"+dept+"', "+marks+")");
			 System.out.println("---Inserted---");
			
			 
			 ResultSet rs = stmt.executeQuery("select * from student ");
			 
			 while(rs.next()) {
				 System.out.println("Roll : " + rs.getInt(1));
				 System.out.println("Name : " + rs.getString(2));
				 System.out.println("Dept : " + rs.getString(3));
				 System.out.println("Marks : " + rs.getInt(4));
			 }
			 sc.close();
			con.close();		
	}catch(Exception e) {
		e.printStackTrace();
	}

	}
}
