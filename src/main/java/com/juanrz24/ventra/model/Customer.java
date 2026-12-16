package com.juanrz24.ventra.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCustomer;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_company")
    private Company company;
    private String name;
    private String email;
    private String phone;
    private String address;

    protected Customer() {}

    public Customer(Company company, String name, String email, String phone, String address){
        this.company = company;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }
}
