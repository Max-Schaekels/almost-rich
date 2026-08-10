package be.maximilien.almostrich.security.integration;

import be.maximilien.almostrich.exception.user.InvalidEmailVerificationTokenException;
import be.maximilien.almostrich.user.service.EmailVerificationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EmailVerificationSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmailVerificationService emailVerificationService;

    @Test
    void shouldAllowEmailVerificationWithoutAuthentication() throws Exception
    {
        mockMvc.perform(post("/api/auth/verify-email")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "token": "raw-verification-token"
                                }
                                """))
                .andExpect(status().isNoContent());

        verify(emailVerificationService).verify("raw-verification-token");
    }

    @Test
    void shouldReturnBadRequestForInvalidEmailVerificationToken() throws Exception
    {
        doThrow(new InvalidEmailVerificationTokenException())
                .when(emailVerificationService)
                .verify("invalid-token");

        mockMvc.perform(post("/api/auth/verify-email")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "token": "invalid-token"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("Le lien de vérification est invalide ou a expiré."))
                .andExpect(jsonPath("$.path").value("/api/auth/verify-email"));
    }
}