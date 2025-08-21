package com.muraliborra.amazon_ecommerce.repository;

import com.muraliborra.amazon_ecommerce.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ProductRepositoryTest {

  @Autowired ProductRepository repo;

  @Test
  void search_byNameOrDescription_works() {
    var p = new Product();
    p.setName("Logi Mouse");
    p.setDescription("Wireless device");
    p.setSku("SKU-TEST-1");
    p.setPrice(new BigDecimal("123.45"));
    p.setStock(10);
    repo.save(p);

    Page<Product> page = repo.search("mouse", PageRequest.of(0, 10));
    assertThat(page.getTotalElements()).isGreaterThan(0);
  }
}
