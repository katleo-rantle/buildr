package org.katleo.buildr.company.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.katleo.buildr.company.domain.entities.CompanyEntity;
import org.katleo.buildr.company.dto.CompanyRequest;
import org.katleo.buildr.company.dto.CompanyResponse;
import org.katleo.buildr.company.repository.CompanyRepository;
import org.katleo.buildr.identity.domain.entities.Role;
import org.katleo.buildr.identity.domain.entities.UserEntity;
import org.katleo.buildr.identity.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class CompanyService {
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public CompanyResponse provisionNewCompany(CompanyRequest request) {
        // 1. Guard: Check if slug or email already exists
        if (companyRepository.existsBySlug(request.slug())) {
            throw new IllegalStateException("Slug already taken.");
        }
        if (userRepository.existsByEmail(request.adminEmail())) {
            throw new IllegalStateException("Admin email already registered.");
        }

        // 2. Create the Tenant
        CompanyEntity company = new CompanyEntity(request.name(), request.slug());
        company = companyRepository.save(company);

        // 3. Create the Tenant Admin User
        UserEntity admin = new UserEntity();
        admin.setEmail(request.adminEmail());
        admin.setFirstName(request.adminFirstName());
        admin.setLastName(request.adminLastName());
        admin.setRole(Role.COMPANY_ADMIN); // This is the 'Tenant Admin', not Super Admin
        admin.setPassword(passwordEncoder.encode("ChangeMe123!")); // Default password

        // CRITICAL: Manually link the company since TenantContext is null for the Super Admin
        admin.setCompanyId(company.getId());

        userRepository.save(admin);

        return new CompanyResponse(
                company.getId(),
                company.getName(),
                company.getSlug(),
                company.isActive(),
                admin.getEmail()
        );
    }
}