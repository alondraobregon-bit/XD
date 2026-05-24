package utec.marv.proyecto1yuju_proy5.repository;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import utec.marv.proyecto1yuju_proy5.entity.User;
import utec.marv.proyecto1yuju_proy5.entity.UserRole;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class UserRepositoryTest {
    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldFindUserWhenEmailExists() {
        User user = user();
        userRepository.save(user);

        assertThat(userRepository.findByEmail("ana@test.com")).isPresent();
        assertThat(userRepository.existsByUsername("ana")).isTrue();
    }

    private User user() {
        User user = new User();
        user.setFirstName("Ana");
        user.setLastName("Lopez");
        user.setEmail("ana@test.com");
        user.setPassword("encoded");
        user.setUsername("ana");
        user.setAge(20);
        user.setRole(UserRole.STUDENT);
        return user;
    }
}
