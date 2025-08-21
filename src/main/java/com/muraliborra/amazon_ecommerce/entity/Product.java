package com.muraliborra.amazon_ecommerce.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Product is a concrete JPA entity that inherits: - id
 * (Long, @Id, @GeneratedValue) - version (optimistic locking) - createdAt /
 * updatedAt (auditing) from BaseEntity.
 *
 * Design notes: - sku is unique and required. - name is required, capped at 120
 * chars. - description is optional, up to 2000 chars. - price uses BigDecimal
 * with precision/scale suitable for money. - stock is a simple integer
 * quantity.
 */
@Entity
@Table(name = "products", indexes = { @Index(name = "uk_products_sku", columnList = "sku", unique = true) })
public class Product extends BaseEntity {

	@Column(nullable = false, length = 120)
	private String name;

	@Column(length = 2000)
	private String description;

	// Business key
	@Column(name = "sku", nullable = false, length = 60, unique = true)
	private String sku;

	@Column(nullable = false, precision = 15, scale = 2)
	private BigDecimal price;

	@Column(nullable = false)
	private Integer stock;

	// --- ctors ---
	public Product() {
	}

	public Product(String name, String description, String sku, BigDecimal price, Integer stock) {
		this.name = name;
		this.description = description;
		this.sku = sku;
		this.price = price;
		this.stock = stock;
	}

	// ...
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "category_id") // nullable allowed for now
	private Category category;

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}
	// ...

	// --- getters/setters ---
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
	} // keep setter so mapper can set it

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

	// --- domain helpers ---
	public void increaseStock(int qty) {
		this.stock = (this.stock == null ? 0 : this.stock) + qty;
	}

	public void decreaseStock(int qty) {
		this.stock = (this.stock == null ? 0 : this.stock) - qty;
	}

	// --- equals/hashCode based on SKU ---
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof Product other))
			return false;
		return Objects.equals(sku, other.sku);
	}

	@Override
	public int hashCode() {
		return Objects.hash(sku);
	}

	@Override
	public String toString() {
		return "Product{id=" + getId() + ", sku='" + sku + '\'' + ", name='" + name + '\'' + ", price=" + price
				+ ", stock=" + stock + '}';
	}
}
