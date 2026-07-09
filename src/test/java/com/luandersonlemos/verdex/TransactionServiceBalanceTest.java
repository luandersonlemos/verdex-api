package com.luandersonlemos.verdex;

import com.luandersonlemos.verdex.domain.entity.Account;
import com.luandersonlemos.verdex.domain.enums.TransactionType;
import com.luandersonlemos.verdex.service.TransactionService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionServiceBalanceTest {

    @Test
    void subtractsBalanceOnOutgoingTransaction() {
        Account account = new Account();
        account.setBalance(new BigDecimal("100.00"));

        TransactionService.applyBalanceChange(account, TransactionType.OUT, new BigDecimal("40.00"));

        assertEquals(new BigDecimal("60.00"), account.getBalance());
    }

    @Test
    void rejectsOutgoingTransactionWithoutBalance() {
        Account account = new Account();
        account.setBalance(new BigDecimal("10.00"));

        assertThrows(IllegalArgumentException.class, () ->
                TransactionService.applyBalanceChange(account, TransactionType.OUT, new BigDecimal("50.00"))
        );
    }
}
