package com.luandersonlemos.verdex.repository;

import com.luandersonlemos.verdex.domain.entity.Account;
import com.luandersonlemos.verdex.domain.entity.Transaction;
import com.luandersonlemos.verdex.domain.enums.TransactionCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, String> {

    List<Transaction> findByAccountOrderByOccurredAtDesc(Account account);

    @Query("""
            SELECT COALESCE(SUM(t.amount), 0)
            FROM Transaction t
            WHERE t.account = :account
              AND t.type = com.luandersonlemos.verdex.domain.enums.TransactionType.IN
              AND t.occurredAt BETWEEN :start AND :end
            """)
    BigDecimal sumIncomeBetween(
            @Param("account") Account account,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    @Query("""
            SELECT COALESCE(SUM(t.amount), 0)
            FROM Transaction t
            WHERE t.account = :account
              AND t.type = com.luandersonlemos.verdex.domain.enums.TransactionType.OUT
              AND t.occurredAt BETWEEN :start AND :end
            """)
    BigDecimal sumExpensesBetween(
            @Param("account") Account account,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    List<Transaction> findByAccountAndCategoryOrderByOccurredAtDesc(
            Account account,
            TransactionCategory category
    );
}
