package com.example.inventory.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;

@Entity
@Table(name = "inventory_transactions")
public class InventoryTransaction {
  public enum Type { IN, OUT, ADJUST }

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  private Product product;

  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 16)
  private Type type;

  @Column(nullable = false)
  private Integer quantity;

  private String reason;

  @Column(nullable = false)
  private OffsetDateTime createdAt;

  @PrePersist
  public void onCreate() { this.createdAt = OffsetDateTime.now(); }

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public Product getProduct() { return product; }
  public void setProduct(Product product) { this.product = product; }
  public Type getType() { return type; }
  public void setType(Type type) { this.type = type; }
  public Integer getQuantity() { return quantity; }
  public void setQuantity(Integer quantity) { this.quantity = quantity; }
  public String getReason() { return reason; }
  public void setReason(String reason) { this.reason = reason; }
  public OffsetDateTime getCreatedAt() { return createdAt; }
}
