import java.sql.*;

public class DBTest {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=InventoryPro;encrypt=true;trustServerCertificate=true";
        String user = "sa";
        String password = "YourStrong!Passw0rd";

        try (Connection c = DriverManager.getConnection(url, user, password);
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) AS ProductCount FROM dbo.Products")) {
            System.out.println("✅ Connected to InventoryPro");
            if (rs.next()) System.out.println("Total products: " + rs.getInt("ProductCount"));
        }
    }
}
