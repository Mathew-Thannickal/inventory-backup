package com.example.inventory.service;

import com.example.inventory.domain.Product;
import com.example.inventory.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ProductServiceTest {
  private ProductRepository repo;
  private ProductService service;

  @BeforeEach
  void setUp() {
    repo = Mockito.mock(ProductRepository.class);
    service = new ProductService(repo);
  }

  @Test
  void list_mapsToDto() {
    Product p = new Product();
    p.setId(1);
    p.setSku("SKU1");
    p.setName("Shoe");
    p.setPrice(BigDecimal.TEN);
    p.setStock(3);

    Mockito.when(repo.findAll(Mockito.any(org.springframework.data.domain.Pageable.class)))
        .thenReturn(new PageImpl<>(List.of(p)));

    Page<com.example.inventory.dto.ProductDto> page = service.list(PageRequest.of(0, 20));
    assertThat(page.getContent()).hasSize(1);
    assertThat(page.getContent().get(0).name()).isEqualTo("Shoe");
  }
}
