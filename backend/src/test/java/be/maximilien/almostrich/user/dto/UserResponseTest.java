package be.maximilien.almostrich.user.dto;

import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.entity.UserStatus;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UserResponseTest {
    @Test
    void shouldCreateResponseFromUser() {
        User user = new User("customer@example.com","hashed-password");

        UserResponse response = UserResponse.from(user);

        assertThat(response.email()).isEqualTo("customer@example.com");
        assertThat(response.status()).isEqualTo(UserStatus.PENDING);
        assertThat(response.id()).isNull();
        assertThat(response.createdAt()).isNull();
        assertThat(response.updatedAt()).isNull();
    }
}
