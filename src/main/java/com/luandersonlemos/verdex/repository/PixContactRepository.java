package com.luandersonlemos.verdex.repository;

import com.luandersonlemos.verdex.domain.entity.PixContact;
import com.luandersonlemos.verdex.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PixContactRepository extends JpaRepository<PixContact, String> {

    List<PixContact> findByUserOrderByNameAsc(User user);
}
