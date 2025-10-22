package com.Tap.app;

import java.sql.*;

public class Update {
 private static Connection c = null;
 private static Statement s = null;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/jdbc_classes";
		String username = "root";
		String password = "Raghu";
		String UPDATE_QUERY="update `employee` " 
				            + "set `salary` = `salary` + 5000 " 
				            + "where `department` = 'finance' ";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			c = DriverManager.getConnection(url,username,password);
			
			s = c.createStatement();
			
			int i = s.executeUpdate(UPDATE_QUERY);
			
			System.out.println(i);
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
