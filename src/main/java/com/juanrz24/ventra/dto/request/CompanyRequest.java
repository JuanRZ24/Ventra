package com.juanrz24.ventra.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CompanyRequest(
        @NotBlank String name,
        @NotBlank String email,
        @NotBlank String password_hash,
        @NotBlank String address,
        @NotNull  Long idPlan
) {


}
