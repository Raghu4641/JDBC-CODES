package com.Tap.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Sales {
	 private static Connection c = null;
	 private static Statement s = null;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/jdbc_classes";
		String username = "root";
		String password = "Raghu";
		String DELETE_QUERY="delete from `employee` where `department` = 'sales' "; 
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			c = DriverManager.getConnection(url,username,password);
			
			s = c.createStatement();
			
			int i = s.executeUpdate(DELETE_QUERY);
			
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
