package org.katleo.buildr.company.dto;

import java.util.UUID;

public record CompanyResponse(
        UUID id,
        String name,
        String slug,
        boolean active,
        String adminEmail
) {
}
