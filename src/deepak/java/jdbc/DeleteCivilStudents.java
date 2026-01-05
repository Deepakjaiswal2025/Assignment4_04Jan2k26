package deepak.java.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteCivilStudents {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "Deepak@3210";
        String driver = "com.mysql.cj.jdbc.Driver";

        try {
        	Class.forName(driver);
        	System.out.println("Driver loaded succsefully....!");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("...connection established successfully....");
            
            Statement stmt = con.createStatement();

            String deleteQuery = "DELETE FROM Stundent WHERE year_of_passing = 2024 AND branch = 'Civil'";

            int rows = stmt.executeUpdate(deleteQuery);
            System.out.println(rows + " record(s) deleted.");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

