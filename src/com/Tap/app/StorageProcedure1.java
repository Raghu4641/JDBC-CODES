package com.Tap.app;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class StorageProcedure1 {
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
			
			
			CallableStatement call = con.prepareCall("{call emp_sal_count(?)}");
			
			System.out.println("Enter the salary:");
			int salCount=sc.nextInt();
			call.setInt(1, salCount);
			
			call.registerOutParameter(1, Types.INTEGER);
			call.execute();
			int res=call.getInt(1);
			System.out.println(res);
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
