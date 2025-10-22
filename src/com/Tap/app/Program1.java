package com.Tap.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
 
public class Program1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/jdbc_classes";
		String username="root";
		String password="Raghu";
	
       //LOAD THE DRIVER CLASS
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
	   //ESTABLISH  CONNECTION
			Connection mycon = DriverManager.getConnection(url, username, password);
			//System.out.print("yesss.....");
		//CREATE A SQL QUERY
		Statement	statement = mycon.createStatement();
		//EXECUTE THE QUERY
		ResultSet res = statement.executeQuery("SELECT * from employee");
		//PROCESS THE RESULT
		
		//printTable(res);
		
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	public static void printTable(Connection myCon) throws SQLException  {
		// TODO Auto-generated method stub
		Statement	statement = myCon.createStatement();
		ResultSet res = statement.executeQuery("SELECT * from employee");
		System.out.println("----------------------------------------");
		while(res.next()) 
		{
			//System.out.print(res.getInt(1)+","+res.getString(2)+","+res.getString(3)+","+res.getString(4)+","+res.getInt(5));
		    //System.out.println();
		    System.out.printf("| %d | %-7s | %-17s | %-7s |%d\n",res.getInt(1),res.getString(2),res.getString(3),res.getString(4),res.getInt(5));
		    //System.out.println();
		}
		System.out.println("-----------------------------------------");
		
	}
	

}
