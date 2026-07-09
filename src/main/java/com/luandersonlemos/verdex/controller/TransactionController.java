package com.luandersonlemos.verdex.controller;

import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.dto.request.CreateTransactionRequest;
import com.luandersonlemos.verdex.dto.response.TransactionResponse;
import com.luandersonlemos.verdex.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public List<TransactionResponse> list(
            @AuthenticationPrincipal User user,
            @RequestParam(required = false) String category
    ) {
        return transactionService.listTransactions(user, category);
    }

    @GetMapping("/{id}")
    public TransactionResponse getById(
            @AuthenticationPrincipal User user,
            @PathVariable String id
    ) {
        return transactionService.getTransaction(user, id);
    }

    @PostMapping
    public TransactionResponse create(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody CreateTransactionRequest request
    ) {
        return transactionService.createTransaction(user, request);
    }
}
