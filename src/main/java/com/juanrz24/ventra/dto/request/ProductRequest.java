package com.juanrz24.ventra.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank @Size(max = 10) String sku,
        @NotBlank @Size(max = 100) String  name,
        @NotBlank @Size(max = 200) String description,
        @NotNull @Positive @Digits(integer = 5, fraction = 2) BigDecimal price
        ) {
}
