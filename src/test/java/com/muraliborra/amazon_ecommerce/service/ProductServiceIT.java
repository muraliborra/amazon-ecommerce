package com.muraliborra.amazon_ecommerce.service;

import com.muraliborra.amazon_ecommerce.dto.common.PageResponse;
import com.muraliborra.amazon_ecommerce.dto.product.*;
import com.muraliborra.amazon_ecommerce.exception.ConflictException;
import com.muraliborra.amazon_ecommerce.repository.ProductRepository;
import com.muraliborra.amazon_ecommerce.service.core.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
class ProductServiceIT {

	@Autowired
	ProductService service;
	@Autowired
	ProductRepository repo;

	private ProductCreateRequest newProduct(String suffix) {
		ProductCreateRequest dto = new ProductCreateRequest();
		dto.setName("Mouse " + suffix);
		dto.setDescription("Wireless");
		dto.setSku("SKU-" + suffix);
		dto.setPrice(new BigDecimal("49.90"));
		dto.setStock(25);
		return dto;
	}

	@Test
	void create_get_list_update_delete_flow() {
		// create
		var created = service.create(newProduct("" + System.nanoTime()));
		assertThat(created.getId()).isNotNull();

		// get by id
		var byId = service.get(created.getId());
		assertThat(byId.getSku()).isEqualTo(created.getSku());

		// list
		PageResponse<ProductResponse> page = service.list("mouse", 0, 10, "createdAt", Sort.Direction.DESC);
		assertThat(page.getTotalElements()).isGreaterThan(0);

		// update (partial)
		ProductUpdateRequest upd = new ProductUpdateRequest();
		upd.setName("Mouse Pro");
		upd.setPrice(new BigDecimal("59.90"));
		var after = service.update(created.getId(), upd);
		assertThat(after.getName()).isEqualTo("Mouse Pro");
		assertThat(after.getPrice()).isEqualByComparingTo("59.90");

		// delete
		service.delete(created.getId());
		assertThat(repo.findById(created.getId())).isEmpty();
	}

	@Test
	void duplicate_sku_throws_ConflictException() {
		String sku = "SKU-DUP-" + System.nanoTime();

		var dto1 = newProduct("A-" + sku);
		dto1.setSku(sku);
		service.create(dto1);

		var dto2 = newProduct("B-" + sku);
		dto2.setSku(sku);

		assertThatThrownBy(() -> service.create(dto2)).isInstanceOf(ConflictException.class)
				.hasMessageContaining("SKU");
	}
}
