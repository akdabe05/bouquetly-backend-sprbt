package com.bouquetly.backend.service;

import com.bouquetly.backend.dto.AddOnRequest;
import com.bouquetly.backend.dto.CreateOrderRequest;
import com.bouquetly.backend.dto.OrderItemRequest;
import com.bouquetly.backend.model.CustomerOrder;
import com.bouquetly.backend.model.CustomerOrderItem;
import com.bouquetly.backend.model.Product;
import com.bouquetly.backend.repository.CustomerOrderRepository;
import com.bouquetly.backend.repository.CustomerOrderItemRepository;
import com.bouquetly.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private CustomerOrderRepository customerOrderRepository;

    @Autowired
    private CustomerOrderItemRepository customerOrderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    @CacheEvict(value = {"orders", "allProducts", "topProducts"}, allEntries = true)
    public CustomerOrder createOrder(CreateOrderRequest request) {
        CustomerOrder order = new CustomerOrder();
        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setCustomerPhone(request.getCustomerPhone());
        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setCity(request.getCity());
        order.setPostalCode(request.getPostalCode());
        order.setPaymentMethod(request.getPaymentMethod());
        order.setSpecialNotes(request.getSpecialNotes());
        order.setTotalAmount(request.getTotalAmount());
        order.setOrderStatus("pending");
        order.setOrderDate(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        CustomerOrder savedOrder = customerOrderRepository.save(order);

        BigDecimal calculatedTotal = BigDecimal.ZERO;

        for (com.bouquetly.backend.dto.OrderItemRequest item : request.getItems()) {
            Optional<Product> productOpt = productRepository.findById(item.getProductId());
            if (productOpt.isEmpty()) {
                throw new RuntimeException("Product not found with id: " + item.getProductId());
            }

            Product product = productOpt.get();
            BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            
            // Add add-ons to the subtotal
            if (item.getAddOns() != null) {
                for (Object addOnObj : item.getAddOns()) {
                    if (addOnObj instanceof AddOnRequest) {
                        AddOnRequest addOn = (AddOnRequest) addOnObj;
                        subtotal = subtotal.add(addOn.getPrice());
                    }
                }
            }
            
            calculatedTotal = calculatedTotal.add(subtotal);

            CustomerOrderItem orderItem = new CustomerOrderItem();
            orderItem.setCustomerOrder(savedOrder);
            orderItem.setProductId(item.getProductId());
            orderItem.setProductName(product.getName());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(product.getPrice());
            orderItem.setSubtotal(subtotal);

            customerOrderItemRepository.save(orderItem);

            product.setOrdersCount(product.getOrdersCount() + item.getQuantity());
            productRepository.save(product);
        }

        if (calculatedTotal.compareTo(request.getTotalAmount()) != 0) {
            throw new RuntimeException("Total amount mismatch. Expected: " + calculatedTotal + ", Received: " + request.getTotalAmount());
        }

        return savedOrder;
    }

    @Cacheable(value = "orders", key = "#id")
    public Optional<CustomerOrder> getOrderById(Integer id) {
        return customerOrderRepository.findById(id);
    }

    @Cacheable("orders")
    public java.util.List<CustomerOrder> getAllOrders() {
        return customerOrderRepository.findAll();
    }
}