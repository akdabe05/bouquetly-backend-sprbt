package com.bouquetly.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class AddOnRequest {
    
    @NotBlank
    private String name;
    
    @NotNull
    private BigDecimal price;

    // Constructors
    public AddOnRequest() {}

    public AddOnRequest(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}