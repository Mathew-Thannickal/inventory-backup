package com.example.inventory.dto;

import java.math.BigDecimal;

public record ProductDto(Integer id, String sku, String name, BigDecimal price, String thumbnailUrl, Integer stock) {}
