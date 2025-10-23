import java.sql.*;

public class DB {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=InventoryPro;encrypt=true;trustServerCertificate=true";
    private static final String USER = "sa";
    private static final String PASS = "YourStrong!Passw0rd";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
