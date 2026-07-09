package com.luandersonlemos.verdex.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record SendPixRequest(
        @NotBlank String contactId,
        @NotNull @Positive BigDecimal amount
) {
}
