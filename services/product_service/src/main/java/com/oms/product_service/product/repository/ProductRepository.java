package com.oms.product_service.product.repository;

import com.oms.product_service.product.entity.Product;
import com.oms.product_service.product.enums.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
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

    @Modifying
    @Query("UPDATE Product p " +
            "SET p.stock = p.stock - :quantity, " +
            "p.status = " +
            "CASE " +
                "WHEN p.stock - :quantity=0 " +
                "THEN :outOfStockStatus " +
            "ELSE p.status " +
            "END " +
            "WHERE p.id = :productID AND p.stock>=:quantity")
    int  reuceStock(@Param("productID") Long productID, @Param("quantity") Integer quantity, @Param("outOfStockStatus") ProductStatus outOfStockStatus);
}
