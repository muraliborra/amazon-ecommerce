package com.muraliborra.amazon_ecommerce.mapper;

import com.muraliborra.amazon_ecommerce.dto.product.ProductCreateRequest;
import com.muraliborra.amazon_ecommerce.dto.product.ProductResponse;
import com.muraliborra.amazon_ecommerce.dto.product.ProductUpdateRequest;
import com.muraliborra.amazon_ecommerce.entity.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class ProductMapperTest {

	private final ProductMapper mapper = new ProductMapper();

	@Test
	void toEntity_mapsAllFields() {
		ProductCreateRequest dto = new ProductCreateRequest();
		dto.setName("iPhone");
		dto.setDescription("Apple phone");
		dto.setSku("IP-15");
		dto.setPrice(new BigDecimal("1299.99"));
		dto.setStock(50);

		Product p = mapper.toEntity(dto);

		assertThat(p.getName()).isEqualTo("iPhone");
		assertThat(p.getDescription()).isEqualTo("Apple phone");
		assertThat(p.getSku()).isEqualTo("IP-15");
		assertThat(p.getPrice()).isEqualByComparingTo("1299.99");
		assertThat(p.getStock()).isEqualTo(50);
	}

	@Test
	void updateEntity_updatesOnlyNonNullFields() {
		Product p = new Product();
		p.setName("Old");
		p.setDescription("Old");
		p.setSku("S-1");
		p.setPrice(new BigDecimal("10"));
		p.setStock(1);

		ProductUpdateRequest dto = new ProductUpdateRequest();
		dto.setName("New");
		dto.setDescription(null); // should be ignored
		dto.setPrice(new BigDecimal("12.50"));
		dto.setStock(2);

		mapper.updateEntity(dto, p);

		assertThat(p.getName()).isEqualTo("New");
		assertThat(p.getDescription()).isEqualTo("Old");
		assertThat(p.getPrice()).isEqualByComparingTo("12.50");
		assertThat(p.getStock()).isEqualTo(2);
		// SKU remains unchanged by design
		assertThat(p.getSku()).isEqualTo("S-1");
	}

	@Test
	void toResponse_mapsAllFields() {
		Product p = new Product();
		p.setName("N");
		p.setDescription("D");
		p.setSku("S");
		p.setPrice(new BigDecimal("1.00"));
		p.setStock(3);

		ProductResponse r = mapper.toResponse(p);

		assertThat(r.getName()).isEqualTo("N");
		assertThat(r.getDescription()).isEqualTo("D");
		assertThat(r.getSku()).isEqualTo("S");
		assertThat(r.getPrice()).isEqualByComparingTo("1.00");
		assertThat(r.getStock()).isEqualTo(3);
	}
}
