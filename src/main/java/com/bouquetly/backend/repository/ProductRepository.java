package com.bouquetly.backend.repository;

import com.bouquetly.backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    @Query("SELECT p FROM Product p ORDER BY p.ordersCount DESC")
    List<Product> findTopProductsByOrdersCount();
    
    List<Product> findTop4ByOrderByOrdersCountDesc();
    
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.ordersCount = p.ordersCount + :quantity WHERE p.id = :productId")
    void incrementOrdersCount(@Param("productId") Long productId, @Param("quantity") Integer quantity);
    
    List<Product> findByCategoryId(Long categoryId);
    
    List<Product> findByNameContainingIgnoreCase(String name);
}