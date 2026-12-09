package com.juanrz24.ventra.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CompanyRequest(
        @NotBlank String name,
        @NotBlank String email,
        @NotBlank String Password_hash,
        @NotBlank String Address,
        @NotNull  Long idPlan
) {


}
