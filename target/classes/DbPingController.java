package com.example.inventory;

import org.springframework.web.bind.annotation.*;
import javax.sql.DataSource;
import java.sql.*;

@RestController
@RequestMapping("/api/db")
public class DbPingController {
    private final DataSource dataSource;
    public DbPingController(DataSource dataSource) { this.dataSource = dataSource; }

    @GetMapping("/ping")
    public String ping() throws SQLException {
        try (Connection c = dataSource.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT DB_NAME() AS dbname")) {
            rs.next();
            return "Connected to DB: " + rs.getString("dbname");
        }
    }
}
