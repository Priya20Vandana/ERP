
import java.sql.Connection;
import java.sql.*;
public class LoginDAO {
	

public String authenticateUser(UserBean loginBean)
{
String userName = loginBean.getUserName(); //Keeping user entered values in temporary variables.
String password = loginBean.getUserpass();

Connection con = null;
PreparedStatement pstmt = null;
ResultSet res = null;

String userNameDB = "";
String passwordDB = "";

try
{
 con = DBConnection.createConnection(); //establishing connection
 String sql ="select * from xxgm_login where User_Name= ? and User_Pass=?";
 pstmt = con.prepareStatement(sql); //Statement is used to write queries. Read more about it.
 pstmt.setString(1, userName);
 pstmt.setString(2, password);;
 res = pstmt.executeQuery();
 while(res.next()) // Until next row is present otherwise it return false
 {
	  userNameDB = res.getString("user_name"); //fetch the values present in database
	  passwordDB = res.getString("user_pass");
	 
	  if(userName.equals(userNameDB) && password.equals(passwordDB))
	   {
	      return "SUCCESS"; ////If the user entered values are already present in database, which means user has already registered so I will return SUCCESS message.
	   }
 }
 DBConnection.closeConnection();
}

catch(SQLException e)
{
e.printStackTrace();
}
return "Invalid user credentials"; // Just returning appropriate message otherwise
}
}
