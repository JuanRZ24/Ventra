package com.juanrz24.ventra.controller;


import com.juanrz24.ventra.dto.request.ProductRequest;
import com.juanrz24.ventra.dto.response.ProductResponse;
import com.juanrz24.ventra.model.Product;
import com.juanrz24.ventra.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }


    @GetMapping
    public List<ProductResponse> getProducts() {
        return service.getProducts();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ProductResponse saveProducts(@Valid @RequestBody ProductRequest req){
        return service.save(req);
    }
}

