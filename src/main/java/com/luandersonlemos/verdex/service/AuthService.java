package com.luandersonlemos.verdex.service;

import com.luandersonlemos.verdex.domain.entity.Account;
import com.luandersonlemos.verdex.domain.entity.User;
import com.luandersonlemos.verdex.dto.request.LoginRequest;
import com.luandersonlemos.verdex.dto.response.AuthResponse;
import com.luandersonlemos.verdex.dto.response.UserResponse;
import com.luandersonlemos.verdex.repository.UserRepository;
import com.luandersonlemos.verdex.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    /**
     * Modo portfólio: qualquer credencial retorna o usuário demo (Ana Silva),
     * igual ao front Verdex. Se quiser validação real, use loginStrict().
     */
    public AuthResponse loginPortfolio(LoginRequest request) {
        User demoUser = userRepository.findByEmail("ana.silva@email.com")
                .orElseThrow(() -> new IllegalStateException("Usuário demo não encontrado. Reinicie a API."));

        String token = jwtService.generateToken(demoUser.getId(), demoUser.getEmail());
        return AuthResponse.of(token, UserResponse.from(demoUser));
    }

    public AuthResponse loginStrict(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Credenciais inválidas"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Credenciais inválidas");
        }

        String token = jwtService.generateToken(user.getId(), user.getEmail());
        return AuthResponse.of(token, UserResponse.from(user));
    }
}
