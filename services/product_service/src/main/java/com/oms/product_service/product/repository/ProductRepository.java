package com.oms.product_service.product.repository;

import com.oms.product_service.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    @Query("SELECT p FROM Product p WHERE p.name LIKE CONCAT('%', :value, '%') " +
            "OR LOWER(p.description) LIKE LOWER(CONCAT('%',:value,'%')) " +
            "OR LOWER(p.category) LIKE LOWER(CONCAT('%',:value,'%'))")
    List<Product> findProducts(@Param("value") String value);
}
