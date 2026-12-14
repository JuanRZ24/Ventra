package com.juanrz24.ventra.service;


import com.juanrz24.ventra.dto.request.ProductRequest;
import com.juanrz24.ventra.dto.response.ProductResponse;
import com.juanrz24.ventra.model.Product;
import com.juanrz24.ventra.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class ProductService {

    final ProductRepository repo;


    public ProductService(ProductRepository repo){
        this.repo = repo;
    }



    public List<ProductResponse> getProducts(){
        return repo.findAll().stream().map(ProductResponse::from).toList();

    }




}
