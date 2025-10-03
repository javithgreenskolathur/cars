package org.bank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BankInfo {
	
	static Connection connect ;
	
	public static void main(String[] args) {
		
//		retrieve , add 
		
//		1.intia driver 
//		Class:C
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			
//			2.Db Connect
//			DriverManager:C
			 connect = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","hr","admin");
			
//			3.query in string
			String s ="insert into instagram values(?,?,?,?)";
			
			PreparedStatement ps = connect.prepareStatement(s);
			
			ps.setString(1, "Ram");
			ps.setString(2, "123456");
			ps.setString(3, "ram@213");
			ps.setLong(4, Long.parseLong("7876543210"));
			ps.executeUpdate();
			
			
			connect.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		

		
		
		
		
		
		
		
	}


}
