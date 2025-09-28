package myproject;
import java.sql.*;
public class OracleDBConnection {
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USER = "SYSTEM";
    private static final String PASSWORD = "sneha05";
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        return connection;
    }
    public static void main(String[] args) {
        try {
            Connection conn = OracleDBConnection.getConnection();
            System.out.println("database connected");
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}