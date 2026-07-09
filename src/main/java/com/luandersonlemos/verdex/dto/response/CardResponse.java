package com.luandersonlemos.verdex.dto.response;

import com.luandersonlemos.verdex.domain.entity.VirtualCard;

import java.math.BigDecimal;

public record CardResponse(
        String id,
        String holder,
        String number,
        String expiry,
        String cvv,
        String brand,
        boolean blocked,
        BigDecimal limit,
        BigDecimal used,
        BigDecimal available
) {
    public static CardResponse from(VirtualCard card) {
        BigDecimal available = card.getCreditLimit().subtract(card.getUsed());

        return new CardResponse(
                card.getId(),
                card.getHolder(),
                card.getNumber(),
                card.getExpiry(),
                "•••",
                card.getBrand(),
                card.isBlocked(),
                card.getCreditLimit(),
                card.getUsed(),
                available
        );
    }
}
