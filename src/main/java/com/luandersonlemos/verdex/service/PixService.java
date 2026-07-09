package com.luandersonlemos.verdex.service;

import com.luandersonlemos.verdex.domain.entity.PixContact;
import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.domain.enums.TransactionCategory;
import com.luandersonlemos.verdex.domain.enums.TransactionType;
import com.luandersonlemos.verdex.dto.request.CreateTransactionRequest;
import com.luandersonlemos.verdex.dto.request.SendPixRequest;
import com.luandersonlemos.verdex.dto.response.PixContactResponse;
import com.luandersonlemos.verdex.dto.response.TransactionResponse;
import com.luandersonlemos.verdex.exception.ResourceNotFoundException;
import com.luandersonlemos.verdex.repository.PixContactRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PixService {

    private final PixContactRepository pixContactRepository;
    private final TransactionService transactionService;

    public PixService(PixContactRepository pixContactRepository, TransactionService transactionService) {
        this.pixContactRepository = pixContactRepository;
        this.transactionService = transactionService;
    }

    @Transactional(readOnly = true)
    public List<PixContactResponse> listContacts(User user) {
        return pixContactRepository.findByUserOrderByNameAsc(user).stream()
                .map(PixContactResponse::from)
                .toList();
    }

    @Transactional
    public TransactionResponse sendPix(User user, SendPixRequest request) {
        PixContact contact = pixContactRepository.findById(request.contactId())
                .filter(item -> item.getUser().getId().equals(user.getId()))
                .orElseThrow(() -> new ResourceNotFoundException("Contato PIX não encontrado"));

        return transactionService.createTransaction(user, new CreateTransactionRequest(
                "out",
                "PIX enviado",
                contact.getName(),
                request.amount(),
                TransactionCategory.TRANSFERENCIA.getSlug()
        ));
    }
}
