package com.luandersonlemos.verdex.repository;

import com.luandersonlemos.verdex.domain.entity.InvestmentProduct;
import com.luandersonlemos.verdex.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvestmentProductRepository extends JpaRepository<InvestmentProduct, String> {

    List<InvestmentProduct> findByUserOrderByNameAsc(User user);
}
