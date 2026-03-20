package org.katleo.buildr.base;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;
import org.katleo.buildr.shared.security.TenantContext;

import java.time.Instant;
import java.util.UUID;

@MappedSuperclass
@Getter
@Setter
@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = String.class))
@Filter(name = "tenantFilter", condition = "company_id = :tenantId")
public abstract class BaseTenantEntity {

    @Column(name = "company_id", nullable = true, updatable = false)
    private UUID companyId;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    public void onPrePersist() {
        this.createdAt = Instant.now();
        UUID currentTenant = TenantContext.getTenantId();

        if (this.companyId == null) {
            this.companyId = TenantContext.getTenantId();
        }
        validateTenantPresence();
    }
    protected void validateTenantPresence() {
        if (this.companyId == null) {
            throw new IllegalStateException(
                    "Tenant identity is missing! Entity [" + this.getClass().getSimpleName() +
                            "] requires a companyId but none was provided manually or via TenantContext."
            );
        }
    }

}
