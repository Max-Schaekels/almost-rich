package be.maximilien.almostrich.user.entity;

import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name= "role_assignments")
public class RoleAssignment {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="role_id", nullable=false)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="user_id", nullable=false)
    private User user;

    @Column(name = "assigned_at", nullable = false)
    private OffsetDateTime assignedAt;

    protected RoleAssignment() {}

    public RoleAssignment(User user, Role role) {
        this.role = role;
        this.user = user;
    }

    @PrePersist
    private void beforeInsert() {
        if (this.assignedAt == null) {
            this.assignedAt = OffsetDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Role getRole() {
        return role;
    }

    public OffsetDateTime getAssignedAt() {
        return assignedAt;
    }
}
