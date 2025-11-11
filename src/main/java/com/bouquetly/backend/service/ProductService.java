package com.bouquetly.backend.service;

import com.bouquetly.backend.model.Product;
import com.bouquetly.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Cacheable("allProducts")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Cacheable("topProducts")
    public List<Product> getTopProducts() {
        // Returns top 4 products ordered by orders count
        return productRepository.findTop4ByOrderByOrdersCountDesc();
    }

    @Cacheable(value = "allProducts", key = "#id")
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @CacheEvict(value = {"allProducts", "topProducts"}, allEntries = true)
    public Product incrementOrdersCount(Long productId, Integer quantity) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            product.setOrdersCount(product.getOrdersCount() + quantity);
            return productRepository.save(product);
        }
        throw new RuntimeException("Product not found with id: " + productId);
    }
}