import java.sql.*;
import java.util.Scanner;

public class AdminConsole {

    private static final Scanner sc = new Scanner(System.in);

    public static void start(String username) {
        while (true) {
            System.out.println("\n========= ADMIN CONSOLE =========");
            System.out.println("1. View Products");
            System.out.println("2. Add Product");
            System.out.println("3. Edit Product Price");
            System.out.println("4. Delete Product");
            System.out.println("5. View Reports");
            System.out.println("6. Logout");
            System.out.print("Select an option: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> viewProducts();
                case "2" -> addProduct(username);
                case "3" -> editPrice(username);
                case "4" -> deleteProduct(username);
                case "5" -> Reports.showReports();
                case "6" -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }

    // ------------------------------------------
    // VIEW PRODUCTS
    // ------------------------------------------
    private static void viewProducts() {
        System.out.println("\n=== Product List ===");
        String sql = """
            SELECT TOP 50 p.ProductId, p.Sku, p.Name, p.Price, p.Quantity, c.CategoryName
            FROM dbo.Products p
            LEFT JOIN dbo.Categories c ON p.CategoryId = c.CategoryId
            ORDER BY p.ProductId
            """;

        try (Connection conn = DB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.printf("%-5s %-10s %-25s %-10s %-10s %-15s%n",
                    "ID", "SKU", "Name", "Price", "Qty", "Category");
            System.out.println("--------------------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-10s %-25s ₹%-9.2f %-10d %-15s%n",
                        rs.getInt("ProductId"),
                        rs.getString("Sku"),
                        rs.getString("Name"),
                        rs.getDouble("Price"),
                        rs.getInt("Quantity"),
                        rs.getString("CategoryName") != null ? rs.getString("CategoryName") : "-");
            }

        } catch (SQLException e) {
            System.err.println("Error fetching products: " + e.getMessage());
        }
    }

    // ------------------------------------------
    // ADD PRODUCT
    // ------------------------------------------
    private static void addProduct(String user) {
        System.out.println("\n=== Add New Product ===");
        try {
            System.out.print("SKU: ");
            String sku = sc.nextLine().trim();

            System.out.print("Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Category ID (default 1): ");
            String catInput = sc.nextLine().trim();
            int categoryId = catInput.isEmpty() ? 1 : Integer.parseInt(catInput);

            System.out.print("Supplier ID (default 1): ");
            String supInput = sc.nextLine().trim();
            int supplierId = supInput.isEmpty() ? 1 : Integer.parseInt(supInput);

            System.out.print("Price: ");
            double price = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Initial Quantity: ");
            int qty = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Reorder Level (default 10): ");
            String reInput = sc.nextLine().trim();
            int reorder = reInput.isEmpty() ? 10 : Integer.parseInt(reInput);

            try (Connection conn = DB.connect();
                 PreparedStatement ps = conn.prepareStatement("""
                     INSERT INTO dbo.Products (Sku, Name, CategoryId, SupplierId, Price, Quantity, ReorderLevel, IsActive)
                     VALUES (?, ?, ?, ?, ?, ?, ?, 1)
                 """)) {
                ps.setString(1, sku);
                ps.setString(2, name);
                ps.setInt(3, categoryId);
                ps.setInt(4, supplierId);
                ps.setDouble(5, price);
                ps.setInt(6, qty);
                ps.setInt(7, reorder);
                ps.executeUpdate();

                Logger.log(user, "ADD_PRODUCT", "Added product: " + name);
                System.out.println("✅ Product added successfully.");
            }

        } catch (Exception e) {
            System.err.println("Error adding product: " + e.getMessage());
        }
    }

    // ------------------------------------------
    // EDIT PRICE
    // ------------------------------------------
    private static void editPrice(String user) {
        System.out.println("\n=== Edit Product Price ===");
        try {
            System.out.print("Enter Product ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            System.out.print("New Price: ");
            double price = Double.parseDouble(sc.nextLine().trim());

            try (Connection conn = DB.connect();
                 PreparedStatement ps = conn.prepareStatement(
                         "UPDATE dbo.Products SET Price = ? WHERE ProductId = ?")) {
                ps.setDouble(1, price);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();

                if (rows > 0) {
                    Logger.log(user, "EDIT_PRICE", "Updated price for Product ID " + id);
                    System.out.println("✅ Price updated successfully.");
                } else {
                    System.out.println("⚠️ Product not found.");
                }
            }

        } catch (Exception e) {
            System.err.println("Error updating price: " + e.getMessage());
        }
    }

    // ------------------------------------------
    // DELETE PRODUCT
    // ------------------------------------------
    private static void deleteProduct(String user) {
        System.out.println("\n=== Delete Product ===");
        try {
            System.out.print("Enter Product ID to delete: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            try (Connection conn = DB.connect();
                 PreparedStatement ps = conn.prepareStatement(
                         "DELETE FROM dbo.Products WHERE ProductId = ?")) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();

                if (rows > 0) {
                    Logger.log(user, "DELETE_PRODUCT", "Deleted product ID " + id);
                    System.out.println("✅ Product deleted successfully.");
                } else {
                    System.out.println("⚠️ Product not found.");
                }
            }

        } catch (Exception e) {
            System.err.println("Error deleting product: " + e.getMessage());
        }
    }
}
