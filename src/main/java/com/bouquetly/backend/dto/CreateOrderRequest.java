package com.bouquetly.backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class CreateOrderRequest {
    
    @Valid
    @NotNull
    private CustomerDetails customer;
    
    @Valid
    @NotEmpty
    private List<OrderItemRequest> items;

    // Constructors
    public CreateOrderRequest() {}

    public CreateOrderRequest(CustomerDetails customer, List<OrderItemRequest> items) {
        this.customer = customer;
        this.items = items;
    }

    // Getters and Setters
    public CustomerDetails getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDetails customer) {
        this.customer = customer;
    }

    public List<OrderItemRequest> getItems() {
        return items;
    }

    public void setItems(List<OrderItemRequest> items) {
        this.items = items;
    }

    // Convenience methods for backward compatibility
    public String getCustomerName() {
        return customer != null ? customer.getFullName() : null;
    }

    public String getCustomerEmail() {
        return customer != null ? customer.getEmail() : null;
    }

    public String getCustomerPhone() {
        return customer != null ? customer.getPhone() : null;
    }

    public String getDeliveryAddress() {
        return customer != null ? customer.getAddress() : null;
    }

    public String getCity() {
        return customer != null ? customer.getCity() : null;
    }

    public String getPostalCode() {
        return customer != null ? customer.getPostalCode() : null;
    }

    public String getPaymentMethod() {
        return customer != null ? customer.getPaymentMethod() : null;
    }

    public String getSpecialNotes() {
        return customer != null ? customer.getNotes() : null;
    }

    public java.math.BigDecimal getTotalAmount() {
        if (items == null || items.isEmpty()) {
            return java.math.BigDecimal.ZERO;
        }
        return items.stream()
                .map(item -> item.getPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity())))
                .reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add);
    }

    // Inner class for customer details
    public static class CustomerDetails {
        @NotBlank
        private String fullName;
        
        @NotBlank
        @Email
        private String email;
        
        @NotBlank
        private String phone;
        
        @NotBlank
        private String address;
        
        @NotBlank
        private String city;
        
        private String postalCode;
        
        @NotBlank
        private String paymentMethod;
        
        private String notes;

        // Constructors
        public CustomerDetails() {}

        // Getters and Setters
        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }

        public String getPaymentMethod() {
            return paymentMethod;
        }

        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public String getNotes() {
            return notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }
    }
}