package com.luandersonlemos.verdex.dto.response;

import java.math.BigDecimal;

public record DashboardResponse(
        BigDecimal balance,
        BigDecimal income,
        BigDecimal expenses,
        BigDecimal savingsGoal,
        BigDecimal savingsCurrent
) {
}
