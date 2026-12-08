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
    private Long IdCustomer;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_company")
    private Company company;
    private String Name;
    private String Email;
    private String Phone;
    private String Address;

    protected Customer() {}

    public Customer(Company company, String name, String email, String phone, String address){
        this.company = company;
        this.Name = name;
        this.Email = email;
        this.Phone = phone;
        this.Address = address;
    }
}
