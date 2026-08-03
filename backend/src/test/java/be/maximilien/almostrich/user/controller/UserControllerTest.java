package be.maximilien.almostrich.user.controller;

import be.maximilien.almostrich.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import be.maximilien.almostrich.user.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import be.maximilien.almostrich.exception.user.EmailAlreadyUsedException;
import be.maximilien.almostrich.exception.user.RoleNotFoundException;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    void shouldCreateCustomer() throws Exception {
        User user = new User("customer@example.com","hashed-password");

        when(userService.createCustomer("customer@example.com","Password123")).thenReturn(user);

        mockMvc.perform(
                        post("/api/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                    {
                                      "email": "customer@example.com",
                                      "password": "Password123"
                                    }
                                    """)
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("customer@example.com"))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    void shouldRejectInvalidRequest() throws Exception {
        mockMvc.perform(
                        post("/api/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                    {
                                      "email": "pas-un-email",
                                      "password": "Pass"
                                    }
                                    """)
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value(allOf(containsString("L’adresse e-mail n’est pas valide."), containsString("Le mot de passe doit contenir entre 8 et 72 caractères."))))
                .andExpect(jsonPath("$.path").value("/api/users"))
                .andExpect(jsonPath("$.timestamp").exists());

        verifyNoInteractions(userService);
    }

    @Test
    void shouldReturnConflictWhenEmailIsAlreadyUsed() throws Exception {
        when(userService.createCustomer("customer@example.com","Password123")).thenThrow(new EmailAlreadyUsedException());

        mockMvc.perform(
                        post("/api/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                    {
                                      "email": "customer@example.com",
                                      "password": "Password123"
                                    }
                                    """)
                )
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.error").value("Conflict"))
                .andExpect(jsonPath("$.message").value("Cette adresse e-mail est déjà utilisée."))
                .andExpect(jsonPath("$.path").value("/api/users"))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void shouldReturnInternalServerErrorWhenCustomerRoleIsMissing() throws Exception {
        when(userService.createCustomer("customer@example.com","Password123")).thenThrow(new RoleNotFoundException("CUSTOMER"));

        mockMvc.perform(
                        post("/api/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                    {
                                      "email": "customer@example.com",
                                      "password": "Password123"
                                    }
                                    """)
                )
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.error").value("Internal Server Error"))
                .andExpect(jsonPath("$.message").value("Le rôle demandé est introuvable : CUSTOMER"))
                .andExpect(jsonPath("$.path").value("/api/users"))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}