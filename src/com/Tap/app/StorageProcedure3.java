package com.Tap.app;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StorageProcedure3 {

	
	static String URL="jdbc:mysql://localhost:3306/jdbc_classes";
	static String USERNAME="root";
	static String PASSWORD="Raghu";
	private static Connection con;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			
			
			
			CallableStatement call = con.prepareCall("{call emp_salary(?)}");
			   
			System.out.println("Enter the salary:");
			  int sal=sc.nextInt();
			  call.setInt(1, sal);
			  
			  call.execute();
			  
			  ResultSet res = call.getResultSet();
			  
				System.out.println("---------------------------------------------------");
				while(res.next()) 	{
					//System.out.print(res.getInt(1)+","+res.getString(2)+","+res.getString(3)+","+res.getString(4)+","+res.getInt(5));
				    //System.out.println();
				    System.out.printf("| %d | %-7s | %-17s | %-7s |%d\n",res.getInt(1),res.getString(2),res.getString(3),res.getString(4),res.getInt(5));
				    //System.out.println();
				}
				System.out.println("-----------------------------------------");
		
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
