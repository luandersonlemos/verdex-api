package com.luandersonlemos.verdex.dto.response;

import com.luandersonlemos.verdex.domain.entity.PixContact;

public record PixContactResponse(
        String id,
        String name,
        String key,
        String initials
) {
    public static PixContactResponse from(PixContact contact) {
        return new PixContactResponse(
                contact.getId(),
                contact.getName(),
                contact.getPixKey(),
                contact.getInitials()
        );
    }
}
