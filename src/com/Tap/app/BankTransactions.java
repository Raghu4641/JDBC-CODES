package com.Tap.app;
import java.sql.*;
import java.util.Scanner;
public class BankTransactions {

   static Scanner scan = new Scanner(System.in);
	
	static String URL="jdbc:mysql://localhost:3306/jdbc_classes";
	static String USERNAME="root";
	static String PASSWORD="Raghu";

	private static Connection con;

	private static String UPDATE="UPDATE `employee` SET `salary`=`salary`-? where `name`=?";
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");  
			
			con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			
			Program1.printTable(con);
			  
			con.setAutoCommit(false);
			
			transaction();
			
			Program1.printTable(con);
			
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

	public static void transaction() throws SQLException {
		
		System.out.println("Enter the sender");
		String sender=scan.next();
   
		System.out.println("Enter the receiver");
		String reveiver= scan.next();
		
		System.out.println("Enter the Amount");
		int amount=scan.nextInt();
		
		
		int res1=updateBalance(sender, amount);
		int res2=updateBalance(reveiver, -amount);
	
		System.out.println(res1);
		System.out.println(res2);
		 
		if(isConform(res1,res2)) {
			con.commit();
			System.out.println("TRANSACTION SUCCESSFULL");
		}
		else {
			con.rollback();
			System.out.println("TRANSACTION FAILED");
		}
		
	}

	public static int updateBalance(String sender, int amount) throws SQLException {
		PreparedStatement pstmt=con.prepareStatement(UPDATE);
		 pstmt.setInt(1, amount);
		 pstmt.setString(2,sender);
		 int res = pstmt.executeUpdate();
		 return res;
	}
    public static boolean isConform(int x,int y){
    	System.out.println("Do you want to confirm the transaction?(YES/No");
    	String choice=scan.next();
    
         return choice.equalsIgnoreCase("yes") && x==1 && y==1;
    }
}
