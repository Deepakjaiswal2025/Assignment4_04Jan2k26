package deepak.java.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class InsertStundentDetais {

	public static void main(String[] args) throws ClassNotFoundException {
		
		Scanner sc = new Scanner(System.in);
		
		
		
		try {
			 // 1. Load Driver
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        System.out.println("Driver loaded successfully");

            // 2. Connection details
            String Url = "jdbc:mysql://localhost:3306/college";
            String Username = "root";
            String Password = "Deepak@3210";

            // 3. Establish connection
			
		   Connection con = DriverManager.getConnection(Url,Username,Password);
	        System.out.println("Connection Successfuly....");
	        
	        System.out.println("\n.....Take input from the user...");
	      
			
			System.out.print("enter the id of student: ");
			int id1 = sc.nextInt();
			sc.nextLine();
			
			System.out.print("enter the name of student: ");
			String name1 = sc.nextLine();
			
			System.out.print("enter the email of student: ");
			String email1 = sc.nextLine();
			
			System.out.print("enter the course of student: ");
			String course1 = sc.nextLine();
			
			System.out.print("enter the branch of student: ");
			String branch1 = sc.nextLine();
			
			System.out.print("enter the semester of student: ");
			String sems1 = sc.nextLine();
			
			
			
		
		
			PreparedStatement insertps = con.prepareStatement("Insert into stundent(Id, Name, Email, Course, Branch, Sems) values(?,?,?,?,?,?)" );
			
			insertps.setInt(1, id1);
			
			insertps.setString(2, name1);
			insertps.setString(3, email1);
			insertps.setString(4, course1);
			insertps.setString(5, branch1);
			insertps.setString(6, sems1);
			
			int result = insertps.executeUpdate();
			if(result>0) {
				System.out.println("Record Inserted Successfully...!");
			}else {
				System.out.println("operation failed please try again.....!!");
			}
			
			
			
			 
			 System.out.println("\n........Fetch data on consol from database.........");
			 
			 
			PreparedStatement fetchps = con.prepareStatement("Select * from stundent");
			ResultSet rs = fetchps.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt("Id")+" | "+rs.getString("Name")+" | "+rs.getString("Email")+" | "+rs.getString("Course")+" | "+rs.getString("Branch")+" | "+rs.getString("Sems"));
			}
			
			rs.close();
			con.close();
			insertps.close();
			fetchps.close();
			sc.close();
		}
			catch (Exception e) {
				
				e.printStackTrace();
			}
		

	}

}
