package com.example.inventory.service;

import com.example.inventory.domain.Customer;
import com.example.inventory.dto.CustomerDto;
import com.example.inventory.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {
  private final CustomerRepository repository;
  public CustomerService(CustomerRepository repository) { this.repository = repository; }

  @Transactional(readOnly = true)
  public Page<CustomerDto> search(String search, Pageable pageable) {
    Page<Customer> page = (search == null || search.isBlank())
        ? repository.findAll(pageable)
        : repository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(search, search, pageable);
    return page.map(this::toDto);
  }

  private CustomerDto toDto(Customer c) {
    return new CustomerDto(c.getId(), c.getName(), c.getEmail(), c.getPhone(), c.getAddress());
  }
}
