package com.luandersonlemos.verdex.controller;

import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.dto.response.InvestmentsResponse;
import com.luandersonlemos.verdex.service.InvestmentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/investments")
public class InvestmentController {

    private final InvestmentService investmentService;

    public InvestmentController(InvestmentService investmentService) {
        this.investmentService = investmentService;
    }

    @GetMapping
    public InvestmentsResponse getInvestments(@AuthenticationPrincipal User user) {
        return investmentService.getInvestments(user);
    }
}
