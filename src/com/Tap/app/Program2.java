package com.Tap.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;



public class Program2 {
	private static Connection connection =null;
	private static Statement statement=null;
	//private static ResultSet result = null;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		String url="jdbc:mysql://localhost:3306/jdbc_classes";
		String username="root";
		String password="Raghu";
		String INSERT_QUERY="Insert into employee (id,name,email,department,salary)"
				+"values (8, 'jack', 'jack@gmail.com','finance',50000)";
				
	
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
			
		 connection=DriverManager.getConnection(url,username,password);
		 
		 
		statement =  connection.createStatement();
		
		int i =  statement.executeUpdate(INSERT_QUERY);
		
		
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
