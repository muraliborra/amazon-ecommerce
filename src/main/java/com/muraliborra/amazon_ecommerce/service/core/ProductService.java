package com.muraliborra.amazon_ecommerce.service.core;

import com.muraliborra.amazon_ecommerce.dto.common.PageResponse;
import com.muraliborra.amazon_ecommerce.dto.product.ProductCreateRequest;
import com.muraliborra.amazon_ecommerce.dto.product.ProductResponse;
import com.muraliborra.amazon_ecommerce.dto.product.ProductUpdateRequest;

public interface ProductService {
	ProductResponse create(ProductCreateRequest dto);

	ProductResponse get(Long id); // must throw NotFoundException if absent

	ProductResponse getBySku(String sku); // must throw NotFoundException if absent

	PageResponse<ProductResponse> list(String q, int page, int size, String sortBy,
			org.springframework.data.domain.Sort.Direction dir);

	ProductResponse update(Long id, ProductUpdateRequest dto); // throw NotFoundException if absent

	void delete(Long id); // throw NotFoundException if absent
}
