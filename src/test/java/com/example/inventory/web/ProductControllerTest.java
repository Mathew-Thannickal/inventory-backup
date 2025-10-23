package com.example.inventory.web;

import com.example.inventory.controller.ProductController;
import com.example.inventory.service.ProductService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ProductController.class)
class ProductControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private ProductService productService;

  @Test
  void search_ok() throws Exception {
    var dto = new com.example.inventory.dto.ProductDto(1, "SKU1", "Shoe", BigDecimal.TEN, null, 5);
    Page<com.example.inventory.dto.ProductDto> page = new PageImpl<>(List.of(dto), PageRequest.of(0,20), 1);
    Mockito.when(productService.search(Mockito.any(), Mockito.any())).thenReturn(page);
    mockMvc.perform(get("/api/products").accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk());
  }
}
