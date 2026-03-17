package tekoware.rest_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tekoware.rest_api.Entity.User;



@Repository
public interface UserRepository extends JpaRepository<User, String> {
    Optional<User>findFirstByToken(String token);
}
