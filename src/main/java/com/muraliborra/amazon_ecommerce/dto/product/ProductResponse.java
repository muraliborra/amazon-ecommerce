package com.muraliborra.amazon_ecommerce.dto.product;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

public class ProductResponse {
  private Long id;
  private String name;
  private String description;
  private String sku;
  private BigDecimal price;
  private Integer stock;
  private Instant createdAt;
  private Instant updatedAt;
  private Long version;
  
  private Long categoryId;
  private String categoryName;

  // getters/setters

public Long getId() {
	return id;
}
public String getName() {
	return name;
}
public String getDescription() {
	return description;
}
public String getSku() {
	return sku;
}
public BigDecimal getPrice() {
	return price;
}
public Integer getStock() {
	return stock;
}
public Instant getCreatedAt() {
	return createdAt;
}
public Instant getUpdatedAt() {
	return updatedAt;
}
public Long getVersion() {
	return version;
}
public void setId(Long id) {
	this.id = id;
}
public void setName(String name) {
	this.name = name;
}
public void setDescription(String description) {
	this.description = description;
}
public void setSku(String sku) {
	this.sku = sku;
}
public void setPrice(BigDecimal price) {
	this.price = price;
}
public void setStock(Integer stock) {
	this.stock = stock;
}
public void setCreatedAt(Instant instant) {
	this.createdAt = instant;
}
public void setUpdatedAt(Instant instant) {
	this.updatedAt = instant;
}
public void setVersion(Long version) {
	this.version = version;
}
public Long getCategoryId() {
	return categoryId;
}
public void setCategoryId(Long categoryId) {
	this.categoryId = categoryId;
}
public String getCategoryName() {
	return categoryName;
}
public void setCategoryName(String categoryName) {
	this.categoryName = categoryName;
}

  // getters/setters
}
