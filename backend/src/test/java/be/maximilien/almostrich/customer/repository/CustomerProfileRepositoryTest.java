package be.maximilien.almostrich.customer.repository;

import be.maximilien.almostrich.customer.entity.CustomerProfile;
import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
class CustomerProfileRepositoryTest {

    @Autowired
    private CustomerProfileRepository customerProfileRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldFindCustomerProfileByUserId() {
        User user = new User("customer@example.com","hashed-password");
        user = userRepository.save(user);

        CustomerProfile profile = new CustomerProfile(
                user,
                "John",
                "Doe",
                LocalDate.of(1990, 5, 15),
                "BE",
                "AR-BE-4821",
                "Fortunaville",
                "42, avenue des Licornes Solvables"
        );

        customerProfileRepository.save(profile);

        var result = customerProfileRepository.findByUserId(user.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getFirstName()).isEqualTo("John");
        assertThat(result.get().getLastName()).isEqualTo("Doe");
        assertThat(result.get().getCountryCode()).isEqualTo("BE");
    }

    @Test
    void shouldReturnTrueWhenCustomerProfileExistsForUser() {
        User user = new User("customer@example.com","hashed-password");
        user = userRepository.save(user);

        CustomerProfile profile = new CustomerProfile(
                user,
                "John",
                "Doe",
                LocalDate.of(1990, 5, 15),
                "BE",
                "AR-BE-4821",
                "Fortunaville",
                "42, avenue des Licornes Solvables"
        );

        customerProfileRepository.save(profile);

        boolean exists = customerProfileRepository.existsByUserId(user.getId());

        assertThat(exists).isTrue();
    }
}
