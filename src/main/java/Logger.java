import java.sql.*;

public class Logger {
    public static void log(String user, String action, String details) {
        try (Connection conn = DB.connect();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO dbo.SystemLogs (UserName, Action, Details) VALUES (?, ?, ?)")) {
            ps.setString(1, user);
            ps.setString(2, action);
            ps.setString(3, details);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Log failed: " + e.getMessage());
        }
    }
}
