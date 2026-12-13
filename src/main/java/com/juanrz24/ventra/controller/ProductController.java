package com.juanrz24.ventra.controller;


import com.juanrz24.ventra.dto.response.ProductResponse;
import com.juanrz24.ventra.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }


    @GetMapping
    public List<ProductResponse> getProducts() {
        return service.getProducts();
    }
}

