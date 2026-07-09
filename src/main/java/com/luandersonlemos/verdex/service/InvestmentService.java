package com.luandersonlemos.verdex.service;

import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.dto.response.InvestmentProductResponse;
import com.luandersonlemos.verdex.dto.response.InvestmentsResponse;
import com.luandersonlemos.verdex.repository.InvestmentProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InvestmentService {

    private final InvestmentProductRepository investmentProductRepository;

    public InvestmentService(InvestmentProductRepository investmentProductRepository) {
        this.investmentProductRepository = investmentProductRepository;
    }

    @Transactional(readOnly = true)
    public InvestmentsResponse getInvestments(User user) {
        List<InvestmentProductResponse> products = investmentProductRepository.findByUserOrderByNameAsc(user)
                .stream()
                .map(InvestmentProductResponse::from)
                .toList();

        return InvestmentsResponse.from(products);
    }
}
