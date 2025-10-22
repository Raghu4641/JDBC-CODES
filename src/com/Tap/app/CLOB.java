package com.Tap.app;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class CLOB {

	
	static String URL="jdbc:mysql://localhost:3306/jdbc_classes";
	static String USERNAME="root";
	static String PASSWORD="Raghu";
	private static Connection con;
	private static String CLOB="UPDATE `employ4ee` set `intro`=? where `id`=?";
	private static PreparedStatement pstmt;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			
			pstmt = con.prepareStatement(CLOB);
			System.out.println("Enter id:");
			int id=sc.nextInt();
			pstmt.setInt(2, id);
			
			String path="D:\\Eclipse-workshop\\jdbcClass\\myintro.txt";
			 FileReader fr=new FileReader(path);
			pstmt.setCharacterStream(1, fr);
			
			
			int i=pstmt.executeUpdate();
			System.out.println(i);
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
