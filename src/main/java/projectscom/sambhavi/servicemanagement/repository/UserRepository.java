package projectscom.sambhavi.servicemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import projectscom.sambhavi.servicemanagement.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}