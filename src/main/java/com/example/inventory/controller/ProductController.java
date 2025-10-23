package com.example.inventory.controller;

import com.example.inventory.dto.ProductDto;
import com.example.inventory.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/products")
public class ProductController {
  private final ProductService productService;

  public ProductController(ProductService productService) { this.productService = productService; }

  @GetMapping
  public ResponseEntity<Page<ProductDto>> search(
      @RequestParam(value = "search", required = false) String search,
      @RequestParam(value = "page", defaultValue = "0") int page,
      @RequestParam(value = "size", defaultValue = "20") int size,
      @RequestParam(value = "sort", defaultValue = "id,asc") String sort) {
    String[] parts = sort.split(",");
    Sort s = parts.length == 2 && parts[1].equalsIgnoreCase("desc") ? Sort.by(parts[0]).descending() : Sort.by(parts[0]).ascending();
    Pageable pageable = PageRequest.of(page, size, s);
    Page<ProductDto> result = productService.search(search, pageable);
    return ResponseEntity.ok()
        .cacheControl(CacheControl.maxAge(60, TimeUnit.SECONDS).cachePublic())
        .eTag("W/\"products\"")
        .body(result);
  }

  @GetMapping("/public")
  public Page<ProductDto> publicList(@RequestParam(value = "page", defaultValue = "0") int page,
                                     @RequestParam(value = "size", defaultValue = "20") int size) {
    return productService.list(PageRequest.of(page, size, Sort.by("id").ascending()));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProductDto> getById(@PathVariable Integer id) {
    return productService
        .findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }
}
