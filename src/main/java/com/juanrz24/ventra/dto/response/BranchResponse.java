package com.juanrz24.ventra.dto.response;

import com.juanrz24.ventra.model.Branch;

public record BranchResponse(Long id, String address, String phone, String name) {
    public static BranchResponse from(Branch b){
        return new BranchResponse(b.getIdBranch(),b.getAddress(),b.getPhone(),b.getName());
    }
}
