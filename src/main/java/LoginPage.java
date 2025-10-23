import java.sql.*;
import java.security.MessageDigest;
import java.util.Scanner;

public class LoginPage {
    private static final Scanner sc = new Scanner(System.in);

    private static String hash(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(password.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) sb.append(String.format("%02x", b));
        return sb.toString();
    }

    public static String[] login() {
        System.out.println("===== User Login =====");

        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Username: ");
            String username = sc.nextLine().trim();
            System.out.print("Password: ");
            String password = sc.nextLine().trim();

            try (Connection conn = DB.connect()) {
                PreparedStatement ps = conn.prepareStatement("""
                    SELECT Username, Role 
                    FROM dbo.Users
                    WHERE Username = ? AND CONVERT(VARCHAR(64), HASHBYTES('SHA2_256', ?), 2) =
                          CONVERT(VARCHAR(64), CONVERT(VARBINARY(64), PasswordHash, 1), 2)
                """);
                ps.setString(1, username);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    Logger.log(username, "LOGIN", "User logged in");
                    return new String[]{username, rs.getString("Role")};
                }
                System.out.println("Invalid credentials. Attempts left: " + (3 - attempt));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("Too many failed attempts. Exiting...");
        return null;
    }
}

