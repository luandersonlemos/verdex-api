package com.luandersonlemos.verdex.service;

import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.domain.entity.VirtualCard;
import com.luandersonlemos.verdex.dto.response.CardResponse;
import com.luandersonlemos.verdex.exception.ResourceNotFoundException;
import com.luandersonlemos.verdex.repository.VirtualCardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CardService {

    private final VirtualCardRepository virtualCardRepository;

    public CardService(VirtualCardRepository virtualCardRepository) {
        this.virtualCardRepository = virtualCardRepository;
    }

    @Transactional(readOnly = true)
    public CardResponse getCard(User user) {
        return CardResponse.from(getCardEntity(user));
    }

    @Transactional
    public CardResponse blockCard(User user) {
        VirtualCard card = getCardEntity(user);
        card.setBlocked(true);
        virtualCardRepository.save(card);
        return CardResponse.from(card);
    }

    @Transactional
    public CardResponse unblockCard(User user) {
        VirtualCard card = getCardEntity(user);
        card.setBlocked(false);
        virtualCardRepository.save(card);
        return CardResponse.from(card);
    }

    private VirtualCard getCardEntity(User user) {
        return virtualCardRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Cartão virtual não encontrado"));
    }
}
