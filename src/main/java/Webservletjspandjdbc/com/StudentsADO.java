package Webservletjspandjdbc.com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Webservletjspandjdbc.com.dbConnect.DBConnection;

public class StudentsADO {
	
	public static void insert(Students s) throws ClassNotFoundException, SQLException  {
		//establish connection call db.connect() fron class DBConnection
		Connection con =DBConnection.dbconnect();
		
		//Sql Query
		String str = "insert into studentsdetails (id,name,course,gender) values(?,?,?,?)";
		
		//create prepared statement
		PreparedStatement ps = con.prepareStatement(str);
		
		ps.setInt(1, s.getId());
		ps.setString(2, s.getName());
		ps.setString(3, s.getCourse());
		ps.setString(4, s.getGender());
		
		//Execute update Query
		ps.executeUpdate();
		
		// close db connection
		con.close();
		
	}
	
	public static ArrayList<Students> getdata() throws ClassNotFoundException, SQLException{
		
		ArrayList<Students> list = new ArrayList<>();
		
		Connection con = DBConnection.dbconnect();
		
		String str="Select * from studentsdetails";
		
		PreparedStatement ps = con.prepareStatement(str);
		
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
			int id =rs.getInt(1);
			String name = rs.getString(2);
			String course = rs.getString(3);
			String gender = rs.getString(4);
			
			Students s = new Students(id, name, course, gender);
			list.add(s);
		}
		
		return list;
	}
	
	public static void deleteStudent(int id) throws ClassNotFoundException, SQLException {
		Connection con = DBConnection.dbconnect();
		
		String str =" delete from studentsdetails where id =?";
		
		PreparedStatement ps = con.prepareStatement(str);
		
		ps.setInt(1, id);
		
		ps.executeUpdate();
		
		con.close();
	}
	
	

	
	
	

}
