import java.util.*;

public class MainMenu {
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        List<Product> products = dao.getTopProducts(10);

        System.out.println("\n===== 📊 TOP 10 PRODUCTS IN INVENTORYPRO =====\n");
        System.out.printf("%-6s | %-8s | %-20s | %-9s | %s%n", "ID", "SKU", "NAME", "PRICE", "STOCK");
        System.out.println("---------------------------------------------------------------");

        for (Product p : products) System.out.println(p);

        System.out.println("\n✅ Data loaded successfully.\n");
    }
}
