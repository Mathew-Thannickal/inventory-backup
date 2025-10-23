import java.sql.*;
import java.util.*;

public class POSConsole {
    private static final Scanner sc = new Scanner(System.in);

    public static void start(String username) {
        System.out.println("\n=== Point of Sale ===");
        double subtotal = 0;
        List<int[]> items = new ArrayList<>();

        while (true) {
            System.out.print("Enter Product ID (0 to checkout): ");
            int id = sc.nextInt();
            if (id == 0) break;
            System.out.print("Quantity: ");
            int qty = sc.nextInt();
            items.add(new int[]{id, qty});
        }

        try (Connection conn = DB.connect()) {
            conn.setAutoCommit(false);
            PreparedStatement sale = conn.prepareStatement(
                "INSERT INTO dbo.Sales (UserId, Subtotal, Tax, Total, PaymentMode) VALUES (1, ?, ?, ?, 'Cash')",
                Statement.RETURN_GENERATED_KEYS);
            double total = 0;
            for (int[] it : items) {
                ResultSet p = conn.createStatement()
                        .executeQuery("SELECT Price FROM dbo.Products WHERE ProductId=" + it[0]);
                if (p.next()) subtotal += p.getDouble(1) * it[1];
            }
            double tax = subtotal * 0.18;
            total = subtotal + tax;
            sale.setDouble(1, subtotal);
            sale.setDouble(2, tax);
            sale.setDouble(3, total);
            sale.executeUpdate();

            ResultSet keys = sale.getGeneratedKeys();
            keys.next();
            int saleId = keys.getInt(1);

            PreparedStatement si = conn.prepareStatement(
                "INSERT INTO dbo.SaleItems (SaleId, ProductId, Quantity, UnitPrice) VALUES (?, ?, ?, ?)");
            for (int[] it : items) {
                ResultSet p = conn.createStatement()
                        .executeQuery("SELECT Price FROM dbo.Products WHERE ProductId=" + it[0]);
                if (p.next()) {
                    si.setInt(1, saleId);
                    si.setInt(2, it[0]);
                    si.setInt(3, it[1]);
                    si.setDouble(4, p.getDouble(1));
                    si.addBatch();
                }
            }
            si.executeBatch();
            conn.commit();

            Logger.log(username, "SALE", "Completed Sale #" + saleId + " total ₹" + total);
            System.out.println("✅ Sale complete. Total: ₹" + total);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
