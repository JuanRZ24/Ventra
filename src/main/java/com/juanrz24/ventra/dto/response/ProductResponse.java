package com.juanrz24.ventra.dto.response;

import com.juanrz24.ventra.model.Product;

import java.math.BigDecimal;

public record ProductResponse(Long id, String sku, String name, String description, BigDecimal price) {
    public static ProductResponse from(Product p){
        return new ProductResponse(p.getIdProduct(),p.getSku(),p.getName(),p.getDescription(),p.getPrice());
    }
}
