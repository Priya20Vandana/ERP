import java.sql.Connection;
import java.sql.*;
public class DBConnection {
	static Connection con = null;
	public static Connection createConnection()
	 {
	    try
	    {
	    	System.out.println("Program is starting...");
	    	Class.forName("oracle.jdbc.driver.OracleDriver");
	    	con =  DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","manager");
	    	System.out.println("Connection established in DBConnection");
	    }
	    catch (ClassNotFoundException e)
	    {
	    		e.printStackTrace();
	    }
	    catch (Exception e)
	    {
	    		e.printStackTrace();
	    }
	    return con;
	 }
	
	public static int closeConnection()
	{
		try
		{
			con.close();
			System.out.println("Connection closed in DBConnection");
		}
	    catch (Exception e)
	    {
	    		e.printStackTrace();
	    }
		return(1);
	}
}
