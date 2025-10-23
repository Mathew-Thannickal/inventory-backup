import java.sql.*;
import java.util.*;

public class ProductDAO {
    public List<Product> getTopProducts(int limit) {
        List<Product> list = new ArrayList<>();
        String sql = """
            SELECT TOP (?) p.ProductId, p.Sku, p.Name,
                   CAST(p.Price AS float) AS Price,
                   SUM(v.NetQty) AS Stock
            FROM dbo.vw_StockPerLocation v
            JOIN dbo.Products p ON p.ProductId = v.ProductId
            GROUP BY p.ProductId, p.Sku, p.Name, p.Price
            ORDER BY Stock DESC
        """;

        try (Connection conn = DB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(
                    rs.getInt("ProductId"),
                    rs.getString("Sku"),
                    rs.getString("Name"),
                    rs.getDouble("Price"),
                    rs.getInt("Stock")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
