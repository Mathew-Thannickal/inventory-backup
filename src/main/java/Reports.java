import java.sql.*;
import java.util.*;

public class Reports {
    private static final Scanner sc = new Scanner(System.in);

    public static void showReports() {
        while (true) {
            System.out.println("\n=== Reports ===");
            System.out.println("1. Monthly Sales Summary");
            System.out.println("2. Top 10 Selling Products");
            System.out.println("3. Low Stock Products");
            System.out.println("4. Recent System Logs");
            System.out.println("5. Back");
            System.out.print("Select option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> salesSummary();
                case "2" -> topSelling();
                case "3" -> lowStock();
                case "4" -> recentLogs();
                case "5" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void salesSummary() {
        String sql = "SELECT [Year], [Month], TotalRevenue, TotalSales FROM dbo.vw_SalesSummary ORDER BY [Year] DESC, [Month] DESC";
        try (Connection conn = DB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.printf("%-6s %-6s %-14s %-11s%n", "Year", "Month", "TotalRevenue", "TotalSales");
            while (rs.next()) {
                System.out.printf("%-6d %-6d ₹%-13.2f %-11d%n",
                        rs.getInt("Year"),
                        rs.getInt("Month"),
                        rs.getDouble("TotalRevenue"),
                        rs.getInt("TotalSales"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private static void topSelling() {
        String sql = "SELECT TOP 10 ProductId, Name, TotalSold FROM dbo.vw_TopSellingProducts ORDER BY TotalSold DESC";
        try (Connection conn = DB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.printf("%-8s %-30s %-10s%n", "ProdID", "Name", "Sold");
            while (rs.next()) {
                System.out.printf("%-8d %-30s %-10d%n",
                        rs.getInt("ProductId"),
                        rs.getString("Name"),
                        rs.getInt("TotalSold"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private static void lowStock() {
        String sql = """
            SELECT ProductId, Sku, Name, CurrentStock, ReorderLevel
            FROM dbo.vw_LowStockProducts
            ORDER BY CurrentStock ASC
            """;
        try (Connection conn = DB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.printf("%-8s %-10s %-30s %-12s %-13s%n", "ProdID", "SKU", "Name", "Stock", "ReorderLvl");
            while (rs.next()) {
                System.out.printf("%-8d %-10s %-30s %-12d %-13d%n",
                        rs.getInt("ProductId"),
                        rs.getString("Sku"),
                        rs.getString("Name"),
                        rs.getInt("CurrentStock"),
                        rs.getInt("ReorderLevel"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private static void recentLogs() {
        String sql = "SELECT TOP 20 LogTime, UserName, Action, LEFT(Details, 100) AS Details, LogType FROM dbo.SystemLogs ORDER BY LogTime DESC";
        try (Connection conn = DB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.printf("%-20s %-12s %-16s %-40s %-8s%n", "LogTime", "User", "Action", "Details", "Type");
            while (rs.next()) {
                System.out.printf("%-20s %-12s %-16s %-40s %-8s%n",
                        rs.getTimestamp("LogTime").toString(),
                        rs.getString("UserName"),
                        rs.getString("Action"),
                        rs.getString("Details"),
                        rs.getString("LogType"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
