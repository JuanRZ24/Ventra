package com.juanrz24.ventra.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "Companies")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCompany;

    private String name;

    private String email;

    private String password_hash;

    private String address;

    private Long idPlan;

    protected Company() {}

    public Company (String name, String email, String password_hash, String address){
        this.name = name;
        this.email = email;
        this.password_hash = password_hash;
        this.address = address;
    }



}
