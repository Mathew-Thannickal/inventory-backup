package com.example.inventory.service;

import com.example.inventory.domain.Product;
import com.example.inventory.dto.ProductDto;
import com.example.inventory.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ProductService {
  private final ProductRepository productRepository;

  public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  public Page<ProductDto> search(String search, Pageable pageable) {
    if (search == null || search.isBlank()) {
      return productRepository.findAll(pageable).map(this::toDto);
    }
    return productRepository
        .findByNameContainingIgnoreCaseOrSkuContainingIgnoreCase(search, search, pageable)
        .map(this::toDto);
  }

  public Page<ProductDto> list(Pageable pageable) {
    return productRepository.findAll(pageable).map(this::toDto);
  }

  public Optional<ProductDto> findById(Integer id) {
    return productRepository.findById(id).map(this::toDto);
  }

  private ProductDto toDto(Product p) {
    return new ProductDto(p.getId(), p.getSku(), p.getName(), p.getPrice(), p.getThumbnailUrl(), p.getStock());
  }
}
