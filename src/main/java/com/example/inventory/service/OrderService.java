package com.example.inventory.service;

import com.example.inventory.domain.Order;
import com.example.inventory.dto.OrderDto;
import com.example.inventory.repository.OrderRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
  private final OrderRepository repository;
  public OrderService(OrderRepository repository) { this.repository = repository; }

  public Page<OrderDto> list(Pageable pageable) {
    return repository.findAll(pageable).map(this::toDto);
  }

  private OrderDto toDto(Order o) {
    String customerName = o.getCustomer() != null ? o.getCustomer().getName() : null;
    Integer customerId = o.getCustomer() != null ? o.getCustomer().getId() : null;
    return new OrderDto(o.getId(), customerId, customerName, o.getTotal(), o.getCreatedAt());
  }
}
