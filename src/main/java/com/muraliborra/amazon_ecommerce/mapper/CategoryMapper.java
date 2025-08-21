package com.muraliborra.amazon_ecommerce.mapper;

import com.muraliborra.amazon_ecommerce.dto.category.*;
import com.muraliborra.amazon_ecommerce.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper
		implements GenericMapper<Category, CategoryCreateRequest, CategoryUpdateRequest, CategoryResponse> {
	@Override
	public Category toEntity(CategoryCreateRequest dto) {
		var c = new Category();
		c.setName(dto.getName());
		c.setSlug(dto.getSlug());
		c.setDescription(dto.getDescription());
		return c;
	}

	@Override
	public void updateEntity(CategoryUpdateRequest dto, Category c) {
		if (dto.getName() != null)
			c.setName(dto.getName());
		if (dto.getSlug() != null)
			c.setSlug(dto.getSlug());
		if (dto.getDescription() != null)
			c.setDescription(dto.getDescription());
	}

	@Override
	public CategoryResponse toResponse(Category c) {
		var r = new CategoryResponse();
		r.setId(c.getId());
		r.setName(c.getName());
		r.setSlug(c.getSlug());
		r.setDescription(c.getDescription());
		r.setCreatedAt(c.getCreatedAt());
		r.setUpdatedAt(c.getUpdatedAt());
		return r;
	}
}
