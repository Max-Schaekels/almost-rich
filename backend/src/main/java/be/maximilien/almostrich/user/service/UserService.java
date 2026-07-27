package be.maximilien.almostrich.user.service;

import be.maximilien.almostrich.user.repository.RoleAssignmentRepository;
import be.maximilien.almostrich.user.repository.RoleRepository;
import be.maximilien.almostrich.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.entity.Role;
import be.maximilien.almostrich.user.entity.RoleAssignment;
import be.maximilien.almostrich.exception.EmailAlreadyUsedException;
import be.maximilien.almostrich.exception.RoleNotFoundException;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RoleAssignmentRepository roleAssignmentRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, RoleAssignmentRepository roleAssignmentRepository)
    {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.roleAssignmentRepository = roleAssignmentRepository;
    }

    @Transactional
    public User createCustomer(String email, String passwordHash) {
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new EmailAlreadyUsedException();
        }

        User user = new User(normalizedEmail, passwordHash);

        User savedUser = userRepository.save(user);

        Role customerRole = roleRepository.findByCode("CUSTOMER").orElseThrow(() -> new RoleNotFoundException("CUSTOMER"));

        RoleAssignment roleAssignment = new RoleAssignment(savedUser, customerRole);

        roleAssignmentRepository.save(roleAssignment);

        return savedUser;
    }
}
