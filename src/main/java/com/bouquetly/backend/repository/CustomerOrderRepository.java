package com.bouquetly.backend.repository;

import com.bouquetly.backend.model.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Integer> {
    
    List<CustomerOrder> findByCustomerEmailOrderByOrderDateDesc(String customerEmail);
    
    List<CustomerOrder> findByOrderStatusOrderByOrderDateDesc(String orderStatus);
    
    List<CustomerOrder> findByOrderDateBetweenOrderByOrderDateDesc(LocalDateTime startDate, LocalDateTime endDate);
    
    List<CustomerOrder> findAllByOrderByOrderDateDesc();
}