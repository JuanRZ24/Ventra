package com.juanrz24.ventra.dto.response;

import com.juanrz24.ventra.model.SaleItem;

import java.math.BigDecimal;

public record SaleItemResponse(Long id, Integer quantity, BigDecimal unitPrice, BigDecimal subTotal) {
    public static SaleItemResponse from(SaleItem s){
        return new SaleItemResponse(s.getIdSaleItem(),s.getQuantity(),s.getUnitPrice(),s.getSubtotal());
    }
}
