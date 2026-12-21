package system.assistance.modules.credential.infrastructure.out.persistence.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "rol")
public class RoleEntity {
    @Id
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "rol_id", length = 36, nullable = false)
    private UUID id;

    @Column(name = "name", length = 80, nullable = false, unique = true)
    private String name;

    @Column(name = "description", length = 250)
    private String description;

    @Column(name = "is_active", nullable = false)
    private Boolean active;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    /*@OneToMany(mappedBy = "role")
    private Set<UserRoleEntity> users = new HashSet<>();

    @OneToMany(mappedBy = "role")
    private Set<RolePermissionEntity> permissions = new HashSet<>();*/

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    /*public Set<UserRoleEntity> getUsers() {
        return users;
    }

    public void setUsers(Set<UserRoleEntity> users) {
        this.users = users;
    }

    public Set<RolePermissionEntity> getPermissions() {
        return permissions;
    }

    public void setPermissions(Set<RolePermissionEntity> permissions) {
        this.permissions = permissions;
    }*/
}
