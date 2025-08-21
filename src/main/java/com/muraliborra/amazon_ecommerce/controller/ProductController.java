package com.muraliborra.amazon_ecommerce.controller;

import com.muraliborra.amazon_ecommerce.dto.common.PageResponse;
import com.muraliborra.amazon_ecommerce.dto.product.ProductCreateRequest;
import com.muraliborra.amazon_ecommerce.dto.product.ProductResponse;
import com.muraliborra.amazon_ecommerce.dto.product.ProductUpdateRequest;
import com.muraliborra.amazon_ecommerce.service.core.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for managing products.
 */
@Validated
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    /** Create a new product. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductCreateRequest dto) {
        log.debug("Create product request: {}", dto);
        return service.create(dto);
    }

    /** Get product by numeric id. */
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponse get(@PathVariable @Positive Long id) {
        log.debug("Get product by id: {}", id);
        return service.get(id); // should throw if not found -> mapped to 404 by advice
    }

    /** Get product by SKU (business key). */
    @GetMapping("/by-sku/{sku}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponse getBySku(@PathVariable String sku) {
        log.debug("Get product by sku: {}", sku);
        return service.getBySku(sku); // should throw if not found -> mapped to 404 by advice
    }

    /**
     * List products with optional free-text search, pagination, and sorting.
     * Example: GET /api/products?q=mouse&page=0&size=10&sortBy=createdAt&dir=DESC
     */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public PageResponse<ProductResponse> list(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction dir
    ) {
        log.debug("List products: q='{}', page={}, size={}, sortBy={}, dir={}", q, page, size, sortBy, dir);
        return service.list(q, page, size, sortBy, dir);
    }

    /** Partial update (name/description/price/stock). SKU intentionally immutable. */
    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponse update(@PathVariable @Positive Long id,
                                  @Valid @RequestBody ProductUpdateRequest dto) {
        log.debug("Update product id {} with {}", id, dto);
        return service.update(id, dto); // should throw if not found -> mapped to 404 by advice
    }

    /** Delete product by id. */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable @Positive Long id) {
        log.debug("Delete product id {}", id);
        service.delete(id); // should throw if not found -> mapped to 404 by advice
    }
}
