package be.maximilien.almostrich.user.repository;

import be.maximilien.almostrich.user.entity.RoleAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleAssignmentRepository extends JpaRepository<RoleAssignment, Long> {

    boolean existsByUserIdAndRoleId(Long userId, Long roleId);
}