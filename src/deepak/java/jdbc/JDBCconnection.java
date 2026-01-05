package deepak.java.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCconnection {

	public static void main(String[] args) throws ClassNotFoundException {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter driver: ");
		String driver = sc.nextLine(); // "com.mysql.cj.jdbc.Driver"
		System.out.println("Enter url: ");
		String Url = sc.nextLine(); // jdbc:mysql://localhost:3306/College;
		System.out.println("Enter Username: ");
		String Username = sc.nextLine();    // root
		System.out.println("Enter Password: ");
		String Password = sc.nextLine(); // Deepak@3210
		
	
		
		
		Class.forName(driver);
		System.out.println("Driver loded successfuly..");
		
		try {
			Connection con = DriverManager.getConnection(Url,Username,Password);
		    System.out.println("Connection Successfuly....");
		    con.close();
		    
		} catch (SQLException e) {
			System.out.println("unable to connect please try again....!");
			e.printStackTrace();
		}
		
		

	}

}
