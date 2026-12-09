package com.juanrz24.ventra.dto.response;

import com.juanrz24.ventra.model.Stock;

public record StockResponse(Long id, Integer quantity, Integer minimum) {
    public static StockResponse from(Stock s){
        return new StockResponse(s.getId(),s.getQuantity(),s.getMinimum());
    }
}
