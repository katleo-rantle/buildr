package org.katleo.buildr.company.repository;

import org.katleo.buildr.company.domain.entities.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CompanyRepository  extends JpaRepository<CompanyEntity, UUID> {
    boolean existsBySlug(String slug);
    Optional <CompanyEntity> findBySlug(String slug);
    Optional <CompanyEntity> findByName(String name);
}
