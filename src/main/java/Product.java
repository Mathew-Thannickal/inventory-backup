public class Product {
    private int id;
    private String sku;
    private String name;
    private double price;
    private int stock;

    public Product(int id, String sku, String name, double price, int stock) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format("%-6d | %-8s | %-20s | ₹%-8.2f | %d pcs", id, sku, name, price, stock);
    }
}
