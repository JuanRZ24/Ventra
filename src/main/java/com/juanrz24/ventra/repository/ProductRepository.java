package com.juanrz24.ventra.repository;

import com.juanrz24.ventra.model.Company;
import com.juanrz24.ventra.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepository extends JpaRepository <Product, Long> {


     boolean existsBySkuAndCompany(String sku, Company company);
}
