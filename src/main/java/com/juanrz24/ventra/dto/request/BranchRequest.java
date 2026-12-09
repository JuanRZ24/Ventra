package com.juanrz24.ventra.dto.request;

import jakarta.validation.constraints.NotBlank;

public record BranchRequest(
        @NotBlank String Address,
        @NotBlank String Phone,
        @NotBlank String Name) {
}
