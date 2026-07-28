package be.maximilien.almostrich.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.repository.RoleAssignmentRepository;
import be.maximilien.almostrich.user.repository.RoleRepository;
import be.maximilien.almostrich.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class UserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RoleAssignmentRepository roleAssignmentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void shouldCreateCustomerThroughCompleteApplicationFlow() throws Exception {
        mockMvc.perform(
                        post("/api/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                    {
                                      "email": "integration@example.com",
                                      "password": "Password123"
                                    }
                                    """)
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.email").value("integration@example.com"))
                .andExpect(jsonPath("$.status").value("PENDING"))
                .andExpect(jsonPath("$.createdAt").value(startsWith("20")))
                .andExpect(jsonPath("$.updatedAt").value(startsWith("20")));

        User savedUser = userRepository.findByEmail("integration@example.com").orElseThrow();

        assertThat(savedUser.getPasswordHash()).isNotEqualTo("Password123");

        assertThat(passwordEncoder.matches("Password123",savedUser.getPasswordHash())).isTrue();

        Long customerRoleId = roleRepository.findByCode("CUSTOMER").orElseThrow().getId();

        boolean roleAssigned = roleAssignmentRepository.existsByUserIdAndRoleId(savedUser.getId(),customerRoleId);

        assertThat(roleAssigned).isTrue();
    }
}
