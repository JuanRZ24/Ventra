package com.juanrz24.ventra.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "sale_items")
public class SaleItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long IdSaleItem;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sale")
    private Sale sale;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_product")
    private Product product;
    private Integer Quantity;
    private BigDecimal UnitPrice;
    private BigDecimal Subtotal;

    protected SaleItem() {}

    public SaleItem(Sale sale, Product product, Integer quantity, BigDecimal unitPrice, BigDecimal subtotal){
        this.sale = sale;
        this.product = product;
        this.Quantity = quantity;
        this.UnitPrice = unitPrice;
        this.Subtotal = subtotal;
    }
}

