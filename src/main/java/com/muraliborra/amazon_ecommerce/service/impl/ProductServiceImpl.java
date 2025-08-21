package com.muraliborra.amazon_ecommerce.service.impl;

import com.muraliborra.amazon_ecommerce.dto.common.PageResponse;
import com.muraliborra.amazon_ecommerce.dto.product.*;
import com.muraliborra.amazon_ecommerce.entity.Product;
import com.muraliborra.amazon_ecommerce.exception.ConflictException;
import com.muraliborra.amazon_ecommerce.exception.NotFoundException;
import com.muraliborra.amazon_ecommerce.mapper.ProductMapper;
import com.muraliborra.amazon_ecommerce.repository.CategoryRepository;
import com.muraliborra.amazon_ecommerce.repository.ProductRepository;
import com.muraliborra.amazon_ecommerce.service.core.ProductService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;

    // ✅ Inject all dependencies
    public ProductServiceImpl(ProductRepository productRepository,
                              CategoryRepository categoryRepository,
                              ProductMapper mapper) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    @Override
    public ProductResponse create(ProductCreateRequest dto) {
        // (Ideally add @NotBlank on dto.sku; this is just extra safety)
        String sku = dto.getSku() == null ? "" : dto.getSku().trim();
        if (sku.isEmpty()) throw new ConflictException("SKU is required");

        if (productRepository.existsBySku(sku)) {
            throw new ConflictException("SKU already exists: " + sku);
        }

        Product entity = mapper.toEntity(dto); // mapper should copy name/description/sku/price/stock

        if (dto.getCategoryId() != null) {
            var category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new NotFoundException("Category not found: " + dto.getCategoryId()));
            entity.setCategory(category);
        }

        Product saved = productRepository.save(entity);

        // If your mapper already copies category fields, this line is enough:
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse get(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found: " + id));
        return mapper.toResponse(p);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getBySku(String sku) {
        Product p = productRepository.findBySku(sku.trim())
                .orElseThrow(() -> new NotFoundException("Product not found: " + sku));
        return mapper.toResponse(p);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> list(String q, int page, int size, String sortBy, Sort.Direction dir) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(dir, sortBy));
        Page<Product> pageData = productRepository.search((q == null || q.isBlank()) ? null : q.trim(), pageable);

        var resp = new PageResponse<ProductResponse>();
        resp.setContent(pageData.getContent().stream().map(mapper::toResponse).toList());
        resp.setPage(pageData.getNumber());
        resp.setSize(pageData.getSize());
        resp.setTotalElements(pageData.getTotalElements());
        resp.setTotalPages(pageData.getTotalPages());
        resp.setLast(pageData.isLast());
        return resp;
    }

    @Override
    public ProductResponse update(Long id, ProductUpdateRequest dto) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found: " + id));
        mapper.updateEntity(dto, p); // keep SKU immutable (good!)
        Product saved = productRepository.save(p);
        return mapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found: " + id));
        productRepository.delete(p);
    }
}
