package com.example.inventory.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record OrderDto(Integer id, Integer customerId, String customerName, BigDecimal total, OffsetDateTime createdAt) { }
