package com.muraliborra.amazon_ecommerce.dto.product;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductCreateRequest {

  public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

@NotBlank
  @Size(max = 120)
  private String name;

  @Size(max = 2000)
  private String description;

  @NotBlank
  @Size(max = 60)
  private String sku;

  @NotNull
  @DecimalMin(value = "0.0", inclusive = false)
  private BigDecimal price;

  @NotNull
  @Min(0)
  private Integer stock;
  
  private Long categoryId; // optional
  public Long getCategoryId() { return categoryId; }
  public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }


  // getters/setters

  @Override
  public String toString() {
    return "ProductCreateRequest{name='%s', sku='%s', price=%s, stock=%s}"
        .formatted(name, sku, price, stock);
  }

  // getters and setters ...
}
