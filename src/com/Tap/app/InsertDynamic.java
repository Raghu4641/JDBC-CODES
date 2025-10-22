package com.Tap.app;

import java.sql.*;
import java.util.Scanner;

public class InsertDynamic {
    private static Connection connection;
    private static PreparedStatement preparedStatement;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	  Scanner scan = new Scanner(System.in);
      String url="jdbc:mysql://localhost:3306/jdbc_classes";
      String username="root";
      String password= "Raghu";
		
      String INSERT_QUERY="INSERT into `employee` (`id`,`name`,`email`,`department`,`salary`) values (?,?,?,?,?)";
		try {
			
			
		   Class.forName("com.mysql.cj.jdbc.Driver");
			
		   connection=DriverManager.getConnection(url,username,password);
			
		   Program1. printTable(connection);
		  
		   String choice ;
		   preparedStatement = connection.prepareStatement(INSERT_QUERY);
		  do
		  {  
		
			//user input
		  System.out.println("Enter id: ");
			int id=scan.nextInt();
			System.out.println("Enter name: ");
			String name=scan.next();
			System.out.println("Enter email: ");
			String email=scan.next();
			System.out.println("Enter department: ");
			String department=scan.next();
			System.out.println("Enter salary: ");
			int salary=scan.nextInt();
			
			//set values
			
			preparedStatement.setInt(1, id);
			preparedStatement.setString(2, name);
			preparedStatement.setString(3, email);
			preparedStatement.setString(4, department);
			preparedStatement.setInt(5, salary);
			
			
			preparedStatement.addBatch();
			
			
			 System.out.println("DO you want to enter details of employee?(YES/NO)");
			 choice=scan.next();
			
			} while(choice.equalsIgnoreCase("yes"));	
			
		  
		   int[] res = preparedStatement.executeBatch();
		
			
		 Program1. printTable(connection);
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
