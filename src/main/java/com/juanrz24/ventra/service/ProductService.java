package com.juanrz24.ventra.service;


import com.juanrz24.ventra.dto.request.ProductRequest;
import com.juanrz24.ventra.dto.response.ProductResponse;
import com.juanrz24.ventra.exception.DuplicateSkuException;
import com.juanrz24.ventra.model.Company;
import com.juanrz24.ventra.model.Product;
import com.juanrz24.ventra.repository.CompanyRepository;
import com.juanrz24.ventra.repository.ProductRepository;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class ProductService {

   private final ProductRepository repo;
   private final CompanyRepository comp;
     //temporal
    private static final Long COMPANY_ID = 1L;


    public ProductService(ProductRepository repo,CompanyRepository comp){

        this.repo = repo;
        this.comp = comp;
    }



    public List<ProductResponse> getProducts(){
        return repo.findAll().stream().map(ProductResponse::from).toList();

    }
    @Transactional
    public ProductResponse save(ProductRequest req){
       Company  company = comp.getReferenceById(COMPANY_ID);
        if (repo.existsBySkuAndCompany(req.sku(), company)){
            throw new DuplicateSkuException(req.sku());
        }
        Product product = new Product(company, req.sku(),req.name(),req.description(),req.price());

        Product saved = repo.save(product);
        return ProductResponse.from(saved);

    }




}
