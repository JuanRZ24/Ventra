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
    private Long idBranch;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_company")
    private Company company;

    private String address;

    private String phone;

    private String name;

    protected Branch() {}

    public Branch(Company company, String address, String phone, String name){
        this.company = company;
        this.address = address;
        this.phone = phone;
        this.name = name;
    }




}
