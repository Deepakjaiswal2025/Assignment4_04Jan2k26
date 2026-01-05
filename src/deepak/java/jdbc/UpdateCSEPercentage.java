package deepak.java.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateCSEPercentage {
    public static void main(String[] args) {
		/*
		 * String url = "jdbc:mysql://localhost:3306/college"; String user = "root";
		 * String password = "Deepak@3210";
		 */
    	Scanner sc = new Scanner(System.in);
    	System.out.println("....Take Inpute from user...\n");
		System.out.println("Enter driver: ");
		String driver = sc.nextLine(); // "com.mysql.cj.jdbc.Driver"
		System.out.println("Enter url: ");
		String Url = sc.nextLine(); // jdbc:mysql://localhost:3306/College;
		System.out.println("Enter Username: ");
		String Username = sc.nextLine();    // root
		System.out.println("Enter Password: ");
		String Password = sc.nextLine(); // Deepak@3210

        try {
        	Class.forName(driver);
    		System.out.println("Driver loded successfuly..");
            Connection con = DriverManager.getConnection(Url, Username, Password);
            System.out.println("...connection established successfully....");
            Statement stmt = con.createStatement();

            String updateQuery = "UPDATE Stundent SET percentage = percentage + (percentage * 0.05) " +
                                 "WHERE branch = 'CSE'";

            int rows = stmt.executeUpdate(updateQuery);
            System.out.println(rows + " record(s) updated.");

            con.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

