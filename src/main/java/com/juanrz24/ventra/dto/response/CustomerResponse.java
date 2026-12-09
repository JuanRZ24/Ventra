package com.juanrz24.ventra.dto.response;

import com.juanrz24.ventra.model.Customer;

public record CustomerResponse(Long id, String name, String email, String phone, String address) {
    public static CustomerResponse from(Customer c){
        return new CustomerResponse(c.getIdCustomer(),c.getName(),c.getEmail(),c.getPhone(),c.getAddress());
    }
}
