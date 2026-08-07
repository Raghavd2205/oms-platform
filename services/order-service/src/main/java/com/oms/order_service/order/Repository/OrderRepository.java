package com.oms.order_service.order.Repository;


import com.oms.order_service.order.Dto.ProductSalesResponse;
import com.oms.order_service.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query("SELECT o.productId, o.productName, COUNT(o.id) as totalOrders, SUM(o.quantity) as totalQuantitySold, SUM(o.totalPrice) as totalRevenue " +
            " FROM Order o " +
            "WHERE status <> 'CANCELLED' " +
            "GROUP BY o.productId,o.productName " +
            "ORDER BY SUM(o.totalPrice) DESC")
   List<ProductSalesResponse> productAnalysis();
}
