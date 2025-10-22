package com.Tap.app;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class StorageProcedures {
	static String URL="jdbc:mysql://localhost:3306/jdbc_classes";
	static String USERNAME="root";
	static String PASSWORD="Raghu";
	private static Connection con;
	

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc= new Scanner(System.in);
        
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			//ctrl+2,f to get field variables
			 con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			
			 //calling the stored procedure
			 /*
			  * Store procedures :If we have a set of queries that we need to execute aain and again
			  * that can store in store procedure.
			  */
			 CallableStatement call = con.prepareCall("{call emp_count(?,?)}");
			 
			 System.out.println("Enter the department: ");
			 String dept = sc.next();
			 call.setString(1, dept);
			 
			 call.registerOutParameter(2, Types.INTEGER);
			  call.execute();
			 int res= call.getInt(2);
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
