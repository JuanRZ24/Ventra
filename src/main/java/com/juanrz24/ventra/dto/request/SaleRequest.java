package com.juanrz24.ventra.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SaleRequest(
        @NotNull BigDecimal total,
        @NotNull LocalDate date,
        @NotNull Integer saleNumber
        ) {
}
