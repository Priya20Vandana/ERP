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
			String name = sc.next();
			
			System.out.println("Enter Dept:");
			String dept = sc.next();
			
			System.out.println("Enter marks:");
			int marks = sc.nextInt();
			
			 stmt.executeUpdate("insert into student values("+roll+",'"+name+"', '"+dept+"', "+marks+")");
			 System.out.println("inserted");
			
			con.close();		
	}catch(Exception e) {
		e.printStackTrace();
	}

	}
}
