package com.muraliborra.amazon_ecommerce.dto.category;

import jakarta.validation.constraints.*;

public class CategoryCreateRequest {
	@NotBlank
	@Size(max = 100)
	private String name;

	@NotBlank
	@Size(max = 120)
	private String slug;

	@Size(max = 500)
	private String description;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSlug() {
		return slug;
	}

	public void setSlug(String slug) {
		this.slug = slug;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	// getters/setters
}
