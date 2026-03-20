package org.katleo.buildr.shared.security;

import org.katleo.buildr.shared.exceptions.IllegalTenantStateException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Objects;
import java.util.UUID;

public class TenantContext {
    private static final ThreadLocal<UUID> TENANT =  new ThreadLocal<>();

    public static void setTenantId(UUID tenantId){
        TENANT.set(tenantId);
    }
    public static UUID getTenantId(){
        return  TENANT.get();
    }
    public static UUID requireTenantId(){
        UUID tenantId = getTenantId();
        if(tenantId == null){
            throw new IllegalTenantStateException("No tenant context available. " +
                    "This operation requires a valid tenant but none was set in the current request."
            );
        }
        return tenantId;
    }
    public static boolean isSystemContext(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if( authentication == null || !authentication.isAuthenticated()){
            return false;
        }
        boolean hasSuperAdminRole = authentication.getAuthorities().stream()
                .anyMatch(a -> Objects.equals(a.getAuthority(), "ROLE_SUPER_ADMIN"));
        return hasSuperAdminRole &&  getTenantId() ==  null;
    }
    public static void clear(){
        TENANT.remove();
    }
}
