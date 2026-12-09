package com.juanrz24.ventra.dto.response;

import com.juanrz24.ventra.model.Sale;
import com.juanrz24.ventra.model.StatusPayment;
import com.juanrz24.ventra.model.StatusSale;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SaleResponse(Long id, BigDecimal total, LocalDate date, Integer saleNumber, StatusSale statusSale, StatusPayment statusPayment) {
    public static SaleResponse from(Sale s){
        return  new SaleResponse(s.getIdSale(),s.getTotal(),s.getDate(),s.getSaleNumber(),s.getStatusSale(),s.getStatusPayment());
    }
}
