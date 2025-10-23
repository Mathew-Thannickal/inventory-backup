package com.example.inventory.service;

import com.example.inventory.domain.InventoryTransaction;
import com.example.inventory.dto.InventoryTransactionDto;
import com.example.inventory.repository.InventoryTransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class InventoryTransactionService {
  private final InventoryTransactionRepository repository;
  public InventoryTransactionService(InventoryTransactionRepository repository) { this.repository = repository; }

  public Page<InventoryTransactionDto> list(Pageable pageable) {
    return repository.findAll(pageable).map(this::toDto);
  }

  private InventoryTransactionDto toDto(InventoryTransaction t) {
    Integer productId = t.getProduct() != null ? t.getProduct().getId() : null;
    return new InventoryTransactionDto(t.getId(), productId, t.getType(), t.getQuantity(), t.getReason(), t.getCreatedAt());
  }
}
