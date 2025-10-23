package com.example.inventory;

import org.springframework.web.bind.annotation.*;
import javax.sql.DataSource;
import java.sql.*;
import java.util.*;

@RestController
@RequestMapping("/api/products")
public class ProductsController {
    private final DataSource dataSource;

    public ProductsController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // Simple DTO
    public record ProductRow(int id, String sku, String name, double price, int stock) {}

    @GetMapping("/top")
    public List<ProductRow> topProducts(@RequestParam(defaultValue = "10") int limit) throws SQLException {
        String sql = """
            SELECT TOP (?) ProductId, Sku, Name, Price, Stock
            FROM dbo.Products
            ORDER BY Stock DESC, ProductId ASC
        """;
        List<ProductRow> out = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(new ProductRow(
                            rs.getInt("ProductId"),
                            rs.getString("Sku"),
                            rs.getString("Name"),
                            rs.getDouble("Price"),
                            rs.getInt("Stock")
                    ));
                }
            }
        }
        return out;
    }

    @GetMapping("/count")
    public Map<String, Object> countProducts() throws SQLException {
        String sql = "SELECT COUNT(*) AS cnt FROM dbo.Products";
        try (Connection conn = dataSource.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return Map.of("count", rs.getInt("cnt"));
        }
    }
}
