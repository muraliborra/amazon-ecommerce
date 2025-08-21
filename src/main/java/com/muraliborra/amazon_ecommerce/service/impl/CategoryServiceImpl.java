package com.muraliborra.amazon_ecommerce.service.impl;

import com.muraliborra.amazon_ecommerce.dto.category.*;
import com.muraliborra.amazon_ecommerce.entity.Category;
import com.muraliborra.amazon_ecommerce.exception.ConflictException;
import com.muraliborra.amazon_ecommerce.exception.NotFoundException;
import com.muraliborra.amazon_ecommerce.mapper.CategoryMapper;
import com.muraliborra.amazon_ecommerce.repository.CategoryRepository;
import com.muraliborra.amazon_ecommerce.service.core.CategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository repo;
	private final CategoryMapper mapper;

	public CategoryServiceImpl(CategoryRepository repo, CategoryMapper mapper) {
		this.repo = repo;
		this.mapper = mapper;
	}

	@Override
	public CategoryResponse create(CategoryCreateRequest dto) {
		if (repo.existsBySlug(dto.getSlug().trim()))
			throw new ConflictException("Slug already exists: " + dto.getSlug());
		Category saved = repo.save(mapper.toEntity(dto));
		return mapper.toResponse(saved);
	}

	@Override
	@Transactional(readOnly = true)
	public CategoryResponse get(Long id) {
		Category c = repo.findById(id).orElseThrow(() -> new NotFoundException("Category not found: " + id));
		return mapper.toResponse(c);
	}

	@Override
	@Transactional(readOnly = true)
	public CategoryResponse getBySlug(String slug) {
		Category c = repo.findBySlug(slug.trim())
				.orElseThrow(() -> new NotFoundException("Category not found: " + slug));
		return mapper.toResponse(c);
	}

	@Override
	@Transactional(readOnly = true)
	public java.util.List<CategoryResponse> list() {
		return repo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
	}

	@Override
	public CategoryResponse update(Long id, CategoryUpdateRequest dto) {
		Category c = repo.findById(id).orElseThrow(() -> new NotFoundException("Category not found: " + id));
		mapper.updateEntity(dto, c);
		return mapper.toResponse(repo.save(c));
	}

	@Override
	public void delete(Long id) {
		Category c = repo.findById(id).orElseThrow(() -> new NotFoundException("Category not found: " + id));
		repo.delete(c);
	}
}
