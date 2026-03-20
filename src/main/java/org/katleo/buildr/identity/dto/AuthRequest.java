package org.katleo.buildr.identity.dto;

public record AuthRequest(
        String email,
        String password
) {
}
