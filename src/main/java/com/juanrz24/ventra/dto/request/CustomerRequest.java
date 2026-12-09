package com.juanrz24.ventra.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CustomerRequest(
        @NotBlank String name,
        @NotBlank String email,
        @NotBlank String phone,
        @NotBlank String address
) {
}
