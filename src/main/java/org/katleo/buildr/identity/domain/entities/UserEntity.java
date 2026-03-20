package org.katleo.buildr.identity.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import org.katleo.buildr.base.BaseTenantEntity;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity extends BaseTenantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, updatable = false)
    private Instant created;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof UserEntity other)) return false;
        return id != null && id.equals(other.getId());
    }

    @Override
    protected void validateTenantPresence(){
        if(this.role != Role.SUPER_ADMIN){
            super.validateTenantPresence();
        }
    }
}
