package com.muraliborra.amazon_ecommerce.repository;

import com.muraliborra.amazon_ecommerce.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    @Query("""
           select p
           from Product p
           where (:q is null
               or lower(p.name) like lower(concat('%', :q, '%'))
               or lower(p.description) like lower(concat('%', :q, '%')))
           """)
    Page<Product> search(@Param("q") String q, Pageable pageable);

    // If you prefer derived queries instead of @Query, you can use this and call it with (q, q, pageable):
    // Page<Product> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
    //         String name, String description, Pageable pageable);
}
