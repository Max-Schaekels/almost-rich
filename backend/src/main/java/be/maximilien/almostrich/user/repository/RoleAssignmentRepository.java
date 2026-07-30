package be.maximilien.almostrich.user.repository;

import be.maximilien.almostrich.user.entity.RoleAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoleAssignmentRepository extends JpaRepository<RoleAssignment, Long> {

    boolean existsByUserIdAndRoleId(Long userId, Long roleId);

    List<RoleAssignment> findAllByUserId(Long userId);
}