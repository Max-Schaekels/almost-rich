package be.maximilien.almostrich.user.service;

import be.maximilien.almostrich.user.repository.RoleAssignmentRepository;
import be.maximilien.almostrich.user.repository.RoleRepository;
import be.maximilien.almostrich.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mockito;
import be.maximilien.almostrich.user.entity.Role;
import be.maximilien.almostrich.user.entity.User;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import be.maximilien.almostrich.user.entity.RoleAssignment;
import be.maximilien.almostrich.exception.EmailAlreadyUsedException;
import be.maximilien.almostrich.exception.RoleNotFoundException;



public class UserServiceTest {

    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private RoleAssignmentRepository roleAssignmentRepository;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userRepository = Mockito.mock(UserRepository.class);
        roleRepository = Mockito.mock(RoleRepository.class);
        roleAssignmentRepository = Mockito.mock(RoleAssignmentRepository.class);

        userService = new UserService(userRepository,roleRepository,roleAssignmentRepository);
    }

    @Test
    void shouldNormalizeEmailWhenCreatingCustomer() {
        Role customerRole = new Role("CUSTOMER", "Client");

        when(userRepository.existsByEmail("customer@example.com")).thenReturn(false);

        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        when(roleRepository.findByCode("CUSTOMER")).thenReturn(Optional.of(customerRole));

        userService.createCustomer("  Customer@Example.COM  ","hashed-password");

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);

        verify(userRepository).save(userCaptor.capture());

        User savedUser = userCaptor.getValue();

        assertThat(savedUser.getEmail()).isEqualTo("customer@example.com");

        verify(userRepository).existsByEmail("customer@example.com");
    }

    @Test
    void shouldRejectAlreadyUsedEmail() {
        when(userRepository.existsByEmail("existing@example.com")).thenReturn(true);

        EmailAlreadyUsedException exception = assertThrows(
                EmailAlreadyUsedException.class,
                () -> userService.createCustomer("Existing@Example.com","hashed-password")
        );

        assertThat(exception.getMessage()).isEqualTo("Cette adresse e-mail est déjà utilisée.");

        verify(userRepository).existsByEmail("existing@example.com");

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void shouldAssignCustomerRoleWhenCreatingCustomer() {
        Role customerRole = new Role("CUSTOMER", "Client");

        when(userRepository.existsByEmail("customer@example.com")).thenReturn(false);

        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        when(roleRepository.findByCode("CUSTOMER")).thenReturn(Optional.of(customerRole));

        userService.createCustomer("customer@example.com","hashed-password");

        ArgumentCaptor<RoleAssignment> assignmentCaptor = ArgumentCaptor.forClass(RoleAssignment.class);

        verify(roleAssignmentRepository).save(assignmentCaptor.capture());

        RoleAssignment savedAssignment = assignmentCaptor.getValue();

        assertThat(savedAssignment.getUser().getEmail()).isEqualTo("customer@example.com");

        assertThat(savedAssignment.getRole().getCode()).isEqualTo("CUSTOMER");
    }

    @Test
    void shouldRejectCreationWhenCustomerRoleDoesNotExist() {
        when(userRepository.existsByEmail("customer@example.com")).thenReturn(false);

        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        when(roleRepository.findByCode("CUSTOMER")).thenReturn(Optional.empty());

        RoleNotFoundException exception = assertThrows(
                RoleNotFoundException.class,
                () -> userService.createCustomer("customer@example.com","hashed-password")
        );

        assertThat(exception.getMessage()).isEqualTo("Le rôle demandé est introuvable : CUSTOMER");

        verify(roleAssignmentRepository, never()).save(any(RoleAssignment.class));
    }
}
