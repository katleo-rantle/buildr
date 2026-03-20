package org.katleo.buildr.company.domain.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "companies")
@Getter
@Setter
public class CompanyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String slug; // e.g., "acme-corp" for subdomains

    private boolean active = true;
    private Instant created = Instant.now();

    public CompanyEntity(String name, String slug) {
        this.name = name;
        this.slug = slug.toLowerCase().replaceAll("\\s+", "-");
    }
}
