import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/payroll_db",
                "root",
                "Sandal@17"   // your MySQL password if any
            );

            System.out.println("Connected to DB ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}