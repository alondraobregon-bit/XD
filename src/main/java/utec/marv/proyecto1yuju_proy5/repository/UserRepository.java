package utec.marv.proyecto1yuju_proy5.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import utec.marv.proyecto1yuju_proy5.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
