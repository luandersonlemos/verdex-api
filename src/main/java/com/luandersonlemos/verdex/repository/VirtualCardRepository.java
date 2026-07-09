package com.luandersonlemos.verdex.repository;

import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.domain.entity.VirtualCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VirtualCardRepository extends JpaRepository<VirtualCard, String> {

    Optional<VirtualCard> findByUser(User user);
}
