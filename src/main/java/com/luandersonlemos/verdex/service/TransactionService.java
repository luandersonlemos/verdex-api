package com.luandersonlemos.verdex.service;

import com.luandersonlemos.verdex.domain.entity.Account;
import com.luandersonlemos.verdex.domain.entity.Transaction;
import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.domain.enums.TransactionCategory;
import com.luandersonlemos.verdex.domain.enums.TransactionType;
import com.luandersonlemos.verdex.dto.request.CreateTransactionRequest;
import com.luandersonlemos.verdex.dto.response.TransactionResponse;
import com.luandersonlemos.verdex.exception.ResourceNotFoundException;
import com.luandersonlemos.verdex.repository.AccountRepository;
import com.luandersonlemos.verdex.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> listTransactions(User user, String categorySlug) {
        Account account = getAccount(user);

        List<Transaction> transactions = categorySlug == null || categorySlug.isBlank()
                ? transactionRepository.findByAccountOrderByOccurredAtDesc(account)
                : transactionRepository.findByAccountAndCategoryOrderByOccurredAtDesc(
                        account,
                        TransactionCategory.fromSlug(categorySlug)
                );

        return transactions.stream().map(TransactionResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public TransactionResponse getTransaction(User user, String transactionId) {
        Account account = getAccount(user);

        Transaction transaction = transactionRepository.findById(transactionId)
                .filter(item -> item.getAccount().getId().equals(account.getId()))
                .orElseThrow(() -> new ResourceNotFoundException("Transação não encontrada"));

        return TransactionResponse.from(transaction);
    }

    @Transactional
    public TransactionResponse createTransaction(User user, CreateTransactionRequest request) {
        Account account = getAccount(user);
        TransactionType type = parseType(request.type());
        BigDecimal amount = request.amount();

        applyBalanceChange(account, type, amount);

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setType(type);
        transaction.setTitle(request.title());
        transaction.setSubtitle(request.subtitle());
        transaction.setAmount(amount);
        transaction.setCategory(TransactionCategory.fromSlug(request.category()));
        transaction.setOccurredAt(LocalDateTime.now());

        accountRepository.save(account);
        transactionRepository.save(transaction);

        return TransactionResponse.from(transaction);
    }

    public static void applyBalanceChange(Account account, TransactionType type, BigDecimal amount) {
        if (type == TransactionType.IN) {
            account.setBalance(account.getBalance().add(amount));
            return;
        }

        if (account.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        account.setBalance(account.getBalance().subtract(amount));
    }

    private static TransactionType parseType(String type) {
        return switch (type.toLowerCase()) {
            case "in" -> TransactionType.IN;
            case "out" -> TransactionType.OUT;
            default -> throw new IllegalArgumentException("Tipo inválido. Use in ou out.");
        };
    }

    private Account getAccount(User user) {
        return accountRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Conta não encontrada"));
    }
}
