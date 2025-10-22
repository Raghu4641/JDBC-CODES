package com.Tap.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class updateDynamic {
	  private static Connection connection;
	    private static PreparedStatement preparedStatement;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner	scan=new Scanner(System.in);
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/jdbc_classes";
		String username = "root";
		String password = "Raghu";
		String UPDATE_QUERY="UPDATE `employee` SET `salary` = `salary` + ? WHERE `department`= ?";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection = DriverManager.getConnection(url,username,password);
			Program1.printTable(connection);
			preparedStatement =connection.prepareStatement(UPDATE_QUERY);
			System.out.println("Enter increment value:");
			int inc = scan.nextInt();
			System.out.println("Enter department: ");
			String dept=scan.next();
			preparedStatement.setInt(1, inc);
			preparedStatement.setString(2, dept);
			
			
			int i=preparedStatement.executeUpdate();
			System.out.println(i);
			
			Program1.printTable(connection);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

	}


	}

}
