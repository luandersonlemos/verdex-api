package com.luandersonlemos.verdex.controller;

import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.dto.response.CardResponse;
import com.luandersonlemos.verdex.service.CardService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/card")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping
    public CardResponse getCard(@AuthenticationPrincipal User user) {
        return cardService.getCard(user);
    }

    @PatchMapping("/block")
    public CardResponse blockCard(@AuthenticationPrincipal User user) {
        return cardService.blockCard(user);
    }

    @PatchMapping("/unblock")
    public CardResponse unblockCard(@AuthenticationPrincipal User user) {
        return cardService.unblockCard(user);
    }
}
