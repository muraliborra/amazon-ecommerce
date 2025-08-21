package com.muraliborra.amazon_ecommerce.dto.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class ProductUpdateRequest {
	  @Size(max = 120)
	  private String name;

	  @Size(max = 2000)
	  private String description;

	  // sku intentionally absent/immutable

	  @DecimalMin(value="0.0", inclusive=false)
	  @Digits(integer=13, fraction=2)
	  private BigDecimal price;

	  @Min(0)
	  private Integer stock;
	  
public String getName() {
	return name;
}
public String getDescription() {
	return description;
}
public BigDecimal getPrice() {
	return price;
}
public Integer getStock() {
	return stock;
}
public void setName(String name) {
	this.name = name;
}
public void setDescription(String description) {
	this.description = description;
}
public void setPrice(BigDecimal price) {
	this.price = price;
}
public void setStock(Integer stock) {
	this.stock = stock;
}

  // getters/setters
}
