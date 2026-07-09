package com.luandersonlemos.verdex.controller;

import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.dto.request.SendPixRequest;
import com.luandersonlemos.verdex.dto.response.PixContactResponse;
import com.luandersonlemos.verdex.dto.response.TransactionResponse;
import com.luandersonlemos.verdex.service.PixService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pix")
public class PixController {

    private final PixService pixService;

    public PixController(PixService pixService) {
        this.pixService = pixService;
    }

    @GetMapping("/contacts")
    public List<PixContactResponse> listContacts(@AuthenticationPrincipal User user) {
        return pixService.listContacts(user);
    }

    @PostMapping("/send")
    public TransactionResponse sendPix(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody SendPixRequest request
    ) {
        return pixService.sendPix(user, request);
    }
}
