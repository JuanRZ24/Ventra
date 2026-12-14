package com.juanrz24.ventra.dto.request;

import jakarta.validation.constraints.NotBlank;

public record BranchRequest(
        @NotBlank String address,
        @NotBlank String phone,
        @NotBlank String name) {
}
