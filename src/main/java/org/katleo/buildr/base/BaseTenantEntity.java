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

import java.util.UUID;

@MappedSuperclass
@Getter
@Setter
@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = String.class))
@Filter(name = "tenantFilter", condition = "company_id = :tenantId")
public abstract class BaseTenantEntity {

    @Column(name = "company_id", nullable = false, updatable = false)
    private UUID companyId;

    @PrePersist
    public void onPrePersist() {
        UUID currentTenant = TenantContext.getTenantId();
        if (currentTenant == null) {
            throw new IllegalStateException("Tenant context is missing! Cannot persist entity.");
        }
        this.companyId = currentTenant;
    }
}
