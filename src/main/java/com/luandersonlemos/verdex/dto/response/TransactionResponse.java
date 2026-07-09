package com.luandersonlemos.verdex.dto.response;

import com.luandersonlemos.verdex.domain.entity.Transaction;
import com.luandersonlemos.verdex.domain.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        String id,
        String type,
        String title,
        String subtitle,
        BigDecimal amount,
        String category,
        String categoryLabel,
        LocalDateTime date
) {
    public static TransactionResponse from(Transaction transaction) {
        BigDecimal signedAmount = transaction.getType() == TransactionType.OUT
                ? transaction.getAmount().negate()
                : transaction.getAmount();

        return new TransactionResponse(
                transaction.getId(),
                transaction.getType() == TransactionType.IN ? "in" : "out",
                transaction.getTitle(),
                transaction.getSubtitle(),
                signedAmount,
                transaction.getCategory().getSlug(),
                transaction.getCategory().getLabel(),
                transaction.getOccurredAt()
        );
    }
}
