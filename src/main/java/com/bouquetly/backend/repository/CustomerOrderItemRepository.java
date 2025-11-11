package com.bouquetly.backend.repository;

import com.bouquetly.backend.model.CustomerOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerOrderItemRepository extends JpaRepository<CustomerOrderItem, Long> {
    
    List<CustomerOrderItem> findByCustomerOrderId(Integer orderId);
    
    List<CustomerOrderItem> findByProductId(Long productId);
}