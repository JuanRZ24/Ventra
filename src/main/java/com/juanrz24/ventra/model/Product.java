package com.juanrz24.ventra.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.BigInteger;

@Entity
@Table(name = "Products",
       uniqueConstraints = @UniqueConstraint(columnNames = {"id_company","sku"})
)
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long IdProduct;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_company")
    private Company company;

    private String sku;

    private String Name;

    private String Description;

    private BigDecimal Price;

    protected Product(){}

    public Product(Company company,String sku, String name, String description, BigDecimal price){
        this.company = company;
        this.sku = sku;
        this.Name = name;
        this.Description = description;
        this.Price = price;
    }



}
