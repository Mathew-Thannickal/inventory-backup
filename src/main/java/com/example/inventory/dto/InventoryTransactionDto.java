package com.example.inventory.dto;

import com.example.inventory.domain.InventoryTransaction;
import java.time.OffsetDateTime;

public record InventoryTransactionDto(Integer id, Integer productId, InventoryTransaction.Type type, Integer quantity, String reason, OffsetDateTime createdAt) { }
