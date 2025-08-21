package com.muraliborra.amazon_ecommerce.controller;

import com.muraliborra.amazon_ecommerce.dto.category.*;
import com.muraliborra.amazon_ecommerce.service.core.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

	private final CategoryService service;

	public CategoryController(CategoryService service) {
		this.service = service;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public CategoryResponse create(@Valid @RequestBody CategoryCreateRequest dto) {
		return service.create(dto);
	}

	@GetMapping("/{id}")
	public CategoryResponse get(@PathVariable Long id) {
		return service.get(id);
	}

	@GetMapping("/by-slug/{slug}")
	public CategoryResponse getBySlug(@PathVariable String slug) {
		return service.getBySlug(slug);
	}

	@GetMapping
	public List<CategoryResponse> list() {
		return service.list();
	}

	@PatchMapping("/{id}")
	public CategoryResponse update(@PathVariable Long id, @Valid @RequestBody CategoryUpdateRequest dto) {
		return service.update(id, dto);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}
}
