package com.muraliborra.amazon_ecommerce.service.core;

import com.muraliborra.amazon_ecommerce.dto.category.*;

import java.util.List;

public interface CategoryService {
	CategoryResponse create(CategoryCreateRequest dto);

	CategoryResponse get(Long id);

	CategoryResponse getBySlug(String slug);

	List<CategoryResponse> list(); // simple list for now

	CategoryResponse update(Long id, CategoryUpdateRequest dto);

	void delete(Long id);
}
