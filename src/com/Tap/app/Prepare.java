package com.Tap.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Prepare {
     private static Connection connection;
     private static PreparedStatement preparedStatement;
	public static void main(String[] args) {
		
	Scanner	scan=new Scanner(System.in);
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/jdbc_classes";
		String username = "root";
		String password = "Raghu";
		String SELECT_QUERY="SELECT * from `employee` where `department` = ?";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection = DriverManager.getConnection(url,username,password);
			
			preparedStatement =connection.prepareStatement(SELECT_QUERY);
			System.out.println("Enter dep:");
			preparedStatement.setString(1, scan.next());
			
			
			ResultSet res=preparedStatement.executeQuery();
			//Program1.printTable(res);
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

	}

	}

}
