package Webservletjspandjdbc.com.dbConnect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	public static String url="jdbc:mysql://localhost:3306/Studentregistration";
	public static String user="root";
	public static String password="Shubh007@";
	public static Connection dbconnect() throws SQLException, ClassNotFoundException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection(url,user,password); //
		
		return con;
		
	}

}
