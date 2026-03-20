package org.katleo.buildr.identity.dto;

public record AuthResponse(
        String token,
        String email,
        String role,
        String companyId   // String because your JwtService uses String for "cid"
) {}
