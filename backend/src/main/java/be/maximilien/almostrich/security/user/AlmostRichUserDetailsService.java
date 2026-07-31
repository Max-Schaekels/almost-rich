package be.maximilien.almostrich.security.user;

import be.maximilien.almostrich.user.entity.RoleAssignment;
import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.repository.RoleAssignmentRepository;
import be.maximilien.almostrich.user.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class AlmostRichUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final RoleAssignmentRepository roleAssignmentRepository;

    public AlmostRichUserDetailsService(
            UserRepository userRepository,
            RoleAssignmentRepository roleAssignmentRepository
    ) {
        this.userRepository = userRepository;
        this.roleAssignmentRepository = roleAssignmentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) {
        String normalizedEmail = username.trim().toLowerCase(Locale.ROOT);

        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur introuvable."));

        List<SimpleGrantedAuthority> authorities = roleAssignmentRepository
                .findAllByUserId(user.getId())
                .stream()
                .map(RoleAssignment::getRole)
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getCode()))
                .toList();

        return new AlmostRichUserDetails(user, authorities);
    }
}