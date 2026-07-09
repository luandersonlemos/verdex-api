package com.luandersonlemos.verdex.dto.response;

import com.luandersonlemos.verdex.domain.entity.InvestmentProduct;

import java.math.BigDecimal;

public record InvestmentProductResponse(
        String id,
        String name,
        String type,
        BigDecimal amount,
        BigDecimal yield,
        String rate,
        String risk
) {
    public static InvestmentProductResponse from(InvestmentProduct product) {
        return new InvestmentProductResponse(
                product.getId(),
                product.getName(),
                product.getType(),
                product.getAmount(),
                product.getMonthlyYield(),
                product.getRate(),
                product.getRisk()
        );
    }
}
