package com.juanrz24.ventra.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "branches")
@Getter
@Setter
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long IdBranch;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_company")
    private Company company;

    private String Address;

    private String Phone;

    private String Name;

    protected Branch() {}

    public Branch(Company company, String address, String phone, String name){
        this.company = company;
        this.Address = address;
        this.Phone = phone;
        this.Name = name;
    }




}
