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
    private Long IdCompany;

    private String Name;

    private String Email;

    private String Password_hash;

    private String Address;

    private Long IdPlan;

    protected Company() {}

    public Company (String name, String email, String password_hash, String address){
        this.Name = name;
        this.Email = email;
        this.Password_hash = password_hash;
        this.Address = address;
    }



}
