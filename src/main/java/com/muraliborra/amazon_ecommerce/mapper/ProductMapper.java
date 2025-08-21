package com.muraliborra.amazon_ecommerce.mapper;

import com.muraliborra.amazon_ecommerce.dto.product.ProductCreateRequest;
import com.muraliborra.amazon_ecommerce.dto.product.ProductResponse;
import com.muraliborra.amazon_ecommerce.dto.product.ProductUpdateRequest;
import com.muraliborra.amazon_ecommerce.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper
		implements GenericMapper<Product, ProductCreateRequest, ProductUpdateRequest, ProductResponse> {

	@Override
	public Product toEntity(ProductCreateRequest dto) {
		Product p = new Product();
		p.setName(dto.getName());
		p.setDescription(dto.getDescription());
	    p.setSku(dto.getSku());
		p.setPrice(dto.getPrice());
		p.setStock(dto.getStock());
		return p;
	}

	@Override
	public void updateEntity(ProductUpdateRequest dto, Product p) {
		if (dto.getName() != null)
			p.setName(dto.getName());
		if (dto.getDescription() != null)
			p.setDescription(dto.getDescription());
		//if (dto.getSku() != null)
		//	p.setSku(dto.getSku()); // lock this if your SKU should never change
		if (dto.getPrice() != null)
			p.setPrice(dto.getPrice());
		if (dto.getStock() != null)
			p.setStock(dto.getStock());
	}

	@Override
	public ProductResponse toResponse(Product p) {
		ProductResponse r = new ProductResponse();
		r.setId(p.getId());
		r.setName(p.getName());
		r.setDescription(p.getDescription());
		r.setSku(p.getSku());
		r.setPrice(p.getPrice());
		r.setStock(p.getStock());
		r.setCreatedAt(p.getCreatedAt());
		r.setUpdatedAt(p.getUpdatedAt());
		return r;
	}
}
