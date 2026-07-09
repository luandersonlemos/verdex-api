package com.luandersonlemos.verdex.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateTransactionRequest(
        @NotBlank String type,
        @NotBlank String title,
        @NotBlank String subtitle,
        @NotNull @Positive BigDecimal amount,
        @NotBlank String category
) {
}
