package com.example.inventory.controller;

import com.example.inventory.dto.ProductDto;
import com.example.inventory.service.ProductService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportsController {
  private final ProductService productService;
  public ReportsController(ProductService productService) { this.productService = productService; }

  @GetMapping("/summary")
  public Map<String, Object> summary() {
    // Placeholder: totalSales=0, top 3 products by stock, low stock (<=5)
    List<ProductDto> topProducts = productService
        .list(PageRequest.of(0, 3, Sort.by("stock").descending()))
        .getContent();
    List<ProductDto> lowStock = productService
        .list(PageRequest.of(0, 5, Sort.by("stock").ascending()))
        .getContent();
    return Map.of(
        "totalSales", BigDecimal.ZERO,
        "topProducts", topProducts,
        "lowStock", lowStock
    );
  }
}
