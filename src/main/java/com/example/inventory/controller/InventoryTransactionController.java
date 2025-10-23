package com.example.inventory.controller;

import com.example.inventory.dto.InventoryTransactionDto;
import com.example.inventory.service.InventoryTransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory-transactions")
public class InventoryTransactionController {
  private final InventoryTransactionService service;
  public InventoryTransactionController(InventoryTransactionService service) { this.service = service; }

  @GetMapping
  public Page<InventoryTransactionDto> list(
      @RequestParam(value = "page", defaultValue = "0") int page,
      @RequestParam(value = "size", defaultValue = "20") int size,
      @RequestParam(value = "sort", defaultValue = "id,desc") String sort) {
    String[] parts = sort.split(",");
    Sort s = parts.length == 2 && parts[1].equalsIgnoreCase("desc") ? Sort.by(parts[0]).descending() : Sort.by(parts[0]).ascending();
    Pageable pageable = PageRequest.of(page, size, s);
    return service.list(pageable);
  }
}
