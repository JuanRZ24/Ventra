package com.juanrz24.ventra.dto.response;

import com.juanrz24.ventra.model.Company;

public record CompanyResponse(Long id, String name, String email, String Address, Long idPlan) {
    public static CompanyResponse from(Company c){
        return new CompanyResponse(c.getIdCompany(),c.getName(),c.getEmail(),c.getAddress(),c.getIdPlan());
    }
}
