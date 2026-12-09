package com.juanrz24.ventra.dto.request;

import jakarta.validation.constraints.NotNull;

public record StockRequest(
        @NotNull Integer quantity,
        @NotNull Integer minimum
) {
}
