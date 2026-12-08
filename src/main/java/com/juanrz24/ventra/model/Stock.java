package com.juanrz24.ventra.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "Stocks",
       uniqueConstraints = @UniqueConstraint(columnNames = {"id_product","id_branch"}))
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_product")
    private Product product;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_branch")
    private Branch branch;

    private Integer Quantity;

    private Integer minimum;

    protected Stock() {}

    public Stock (Product product, Branch branch, Integer quantity, Integer minimum){
        this.product = product;
        this.branch = branch;
        this.Quantity = quantity;
        this.minimum = minimum;
    }




}
