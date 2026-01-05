package deepak.java.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DisplayECStudents {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "Deepak@3210";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            
            Statement stmt = con.createStatement();

            String selectQuery = "SELECT * FROM Stundent WHERE Sems = 7 AND Branch = 'EC'";
            ResultSet rs = stmt.executeQuery(selectQuery);

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Branch: " + rs.getString("branch"));
                System.out.println("Semester: " + rs.getInt("semester"));
                System.out.println("Percentage: " + rs.getDouble("percentage"));
                System.out.println("Year of Passing: " + rs.getInt("year_of_passing"));
                System.out.println("------------------------");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
