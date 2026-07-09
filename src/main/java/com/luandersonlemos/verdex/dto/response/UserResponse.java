package com.luandersonlemos.verdex.dto.response;

import com.luandersonlemos.verdex.domain.entity.User;

public record UserResponse(
        String id,
        String name,
        String firstName,
        String email,
        String cpf,
        String pixKey,
        String avatarInitials
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getFirstName(),
                user.getEmail(),
                user.getCpf(),
                user.getPixKey(),
                user.getAvatarInitials()
        );
    }
}
