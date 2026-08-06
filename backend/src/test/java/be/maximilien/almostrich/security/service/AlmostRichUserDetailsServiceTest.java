package be.maximilien.almostrich.security.service;

import be.maximilien.almostrich.security.user.AlmostRichUserDetailsService;
import be.maximilien.almostrich.user.entity.Role;
import be.maximilien.almostrich.user.entity.RoleAssignment;
import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.repository.RoleAssignmentRepository;
import be.maximilien.almostrich.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AlmostRichUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleAssignmentRepository roleAssignmentRepository;

    private AlmostRichUserDetailsService userDetailsService;

    @BeforeEach
    void setUp() {
        userDetailsService = new AlmostRichUserDetailsService(userRepository,roleAssignmentRepository);
    }

    @Test
    void shouldLoadUserWithNormalizedEmailAndCustomerRole() {
        User user = new User("client.test@almostrich.local","$2a$10$hashedPassword");

        Role role = new Role("CUSTOMER", "Client");
        RoleAssignment roleAssignment = new RoleAssignment(user, role);

        when(userRepository.findByEmail("client.test@almostrich.local")).thenReturn(Optional.of(user));

        when(roleAssignmentRepository.findAllByUserId(user.getId())).thenReturn(List.of(roleAssignment));

        UserDetails userDetails = userDetailsService.loadUserByUsername("  CLIENT.TEST@ALMOSTRICH.LOCAL  ");

        assertThat(userDetails.getUsername()).isEqualTo("client.test@almostrich.local");

        assertThat(userDetails.getPassword()).isEqualTo("$2a$10$hashedPassword");

        assertThat(userDetails.getAuthorities())
                .extracting("authority")
                .containsExactly("ROLE_CUSTOMER");

        assertThat(userDetails.isEnabled()).isFalse();
        assertThat(userDetails.isAccountNonLocked()).isTrue();

        verify(userRepository).findByEmail("client.test@almostrich.local");

        verify(roleAssignmentRepository).findAllByUserId(user.getId());
    }

    @Test
    void shouldThrowExceptionWhenUserDoesNotExist() {
        when(userRepository.findByEmail("unknown@almostrich.local")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userDetailsService.loadUserByUsername("unknown@almostrich.local"))
                .isInstanceOf(UsernameNotFoundException.class)
                .hasMessage("Utilisateur introuvable.");
    }
}