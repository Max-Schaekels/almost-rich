package be.maximilien.almostrich.user.repository;

import be.maximilien.almostrich.user.entity.Role;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
public class RoleRepositoryTest {

    @Autowired
    private RoleRepository roleRepository;

    @Test
    void shouldFindRoleByCode() {
        Optional<Role> result = roleRepository.findByCode("CUSTOMER");

        assertThat(result).isPresent();
        assertThat(result.get().getLabel()).isEqualTo("Client");
    }

    @Test
    void shouldReturnTrueWhenRoleCodeExists() {
        boolean exists = roleRepository.existsByCode("ADMIN");

        assertThat(exists).isTrue();
    }
}