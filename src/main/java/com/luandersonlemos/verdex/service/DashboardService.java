package com.luandersonlemos.verdex.service;

import com.luandersonlemos.verdex.domain.entity.Account;
import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.dto.response.DashboardResponse;
import com.luandersonlemos.verdex.exception.ResourceNotFoundException;
import com.luandersonlemos.verdex.repository.AccountRepository;
import com.luandersonlemos.verdex.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class DashboardService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public DashboardService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional(readOnly = true)
    public DashboardResponse getDashboard(User user) {
        Account account = accountRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Conta não encontrada"));

        LocalDate today = LocalDate.now();
        LocalDateTime start = today.withDayOfMonth(1).atStartOfDay();
        LocalDateTime end = today.withDayOfMonth(today.lengthOfMonth()).atTime(LocalTime.MAX);

        BigDecimal income = transactionRepository.sumIncomeBetween(account, start, end);
        BigDecimal expenses = transactionRepository.sumExpensesBetween(account, start, end);

        return new DashboardResponse(
                account.getBalance(),
                income,
                expenses,
                account.getSavingsGoal(),
                account.getSavingsCurrent()
        );
    }
}
