package be.maximilien.almostrich.user.repository;

import be.maximilien.almostrich.user.entity.Role;
import be.maximilien.almostrich.user.entity.RoleAssignment;
import be.maximilien.almostrich.user.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
public class RoleAssignmentRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RoleAssignmentRepository roleAssignmentRepository;

    @Test
    void shouldFindExistingRoleAssignment() {
        User user = new User("assignment@example.com", "hashed-password");
        User savedUser = userRepository.save(user);

        Role customerRole = roleRepository.findByCode("CUSTOMER").orElseThrow();

        RoleAssignment assignment = new RoleAssignment(savedUser, customerRole);
        roleAssignmentRepository.save(assignment);

        boolean exists = roleAssignmentRepository.existsByUserIdAndRoleId(
                savedUser.getId(),
                customerRole.getId()
        );

        assertThat(exists).isTrue();
    }
}