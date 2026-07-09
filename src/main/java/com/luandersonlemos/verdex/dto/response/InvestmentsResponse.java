package com.luandersonlemos.verdex.dto.response;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public record InvestmentsResponse(
        BigDecimal total,
        BigDecimal yield,
        BigDecimal yieldPercent,
        List<InvestmentProductResponse> products
) {
    public static InvestmentsResponse from(List<InvestmentProductResponse> products) {
        BigDecimal total = products.stream()
                .map(InvestmentProductResponse::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal yield = products.stream()
                .map(InvestmentProductResponse::yield)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal yieldPercent = BigDecimal.ZERO;
        if (total.compareTo(BigDecimal.ZERO) > 0) {
            yieldPercent = yield
                    .multiply(BigDecimal.valueOf(100))
                    .divide(total, 2, RoundingMode.HALF_UP);
        }

        return new InvestmentsResponse(total, yield, yieldPercent, products);
    }
}
