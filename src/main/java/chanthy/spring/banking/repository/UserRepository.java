package chanthy.spring.banking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import chanthy.spring.banking.repository.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}