package com.Tap.app;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;


public class BLOB1 {
   
	static String URL="jdbc:mysql://localhost:3306/jdbc_classes";
	static String USERNAME="root";
	static String PASSWORD="Raghu";
	private static Connection con ;
	private static String BLOB ="UPDATE `employee` SET `Dp`=? WHERE `id`=?";
	private static PreparedStatement pstmt;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	 Scanner sc=new Scanner(System.in);
       try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
        con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
		
        pstmt = con.prepareStatement(BLOB);
        System.out.println("Enter the id:");
        int id=sc.nextInt();
        pstmt.setInt(2, id);
		  
       String path="D:\\Eclipse-workshop\\jdbcClass\\Images\\BalaKrishna.jpg";
       try {
		FileInputStream fis = new FileInputStream(path);
		
		pstmt.setBinaryStream(1,fis);
		
		int i = pstmt.executeUpdate();
		
		System.out.println(i);
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
	   } catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	   } catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	}

}
