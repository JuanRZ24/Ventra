package com.juanrz24.ventra.model;

import com.juanrz24.ventra.model.StatusSale;

import jakarta.persistence.*;
import lombok.Getter;

import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "sales",
uniqueConstraints = @UniqueConstraint(columnNames = {"id_branch","sale_number"}))

public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long IdSale;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_customer")
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_branch")
    private Branch branch;

    private BigDecimal Total;

    private LocalDate Date;

    private Integer saleNumber;

    @Enumerated(EnumType.STRING)
    private StatusSale statusSale;

    @Enumerated(EnumType.STRING)
    private StatusPayment statusPayment;

    protected Sale() {}

    public Sale(Customer customer, Branch branch, BigDecimal total, LocalDate date){
        this.customer = customer;
        this.branch = branch;
        this.Total = total;
        this.Date = date;
    }


}
