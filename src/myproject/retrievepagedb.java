package myproject;
import java.sql.*;
import java.io.*;

public class retrievepagedb {

    public void updatecontactfile() {
    	PrintWriter writer = null;
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
        	conn=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","SYSTEM","sneha05");
            stmt = conn.createStatement();
            String query = "SELECT * FROM PhoneDirectory";
            rs = stmt.executeQuery(query);
            
            writer = new PrintWriter(new FileWriter("PhoneDirectory.txt"));
            writer.printf("%-20s %-15s %-5s%n", "Name", "PhoneNumber", "Email");
            writer.println("-------------------------------------------------------------");

            while (rs.next()) {
                String name = rs.getString("name");
                String phone = rs.getString("phone_number");
                String mail = rs.getString("email");
              

                writer.printf("%-20s %-15s %-5s%n", name, phone, mail);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                if (writer != null) writer.close();
            } catch (SQLException  e) {
                e.printStackTrace();
            }
        }
    }
}