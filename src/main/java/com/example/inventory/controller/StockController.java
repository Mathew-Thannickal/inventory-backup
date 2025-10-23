package com.example.inventory.controller;

import com.example.inventory.dto.ProductDto;
import com.example.inventory.service.ProductService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stock")
public class StockController {
  private final ProductService productService;
  public StockController(ProductService productService) { this.productService = productService; }

  @GetMapping("/top")
  public List<ProductDto> top(@RequestParam(defaultValue = "5") int limit) {
    return productService.list(PageRequest.of(0, limit, Sort.by("stock").descending())).getContent();
  }
}
