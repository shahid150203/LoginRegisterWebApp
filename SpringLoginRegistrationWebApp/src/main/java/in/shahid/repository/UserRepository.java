package in.shahid.repository;

import in.shahid.entity.User;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {

    public User findByEmail(String email);
    public User findByEmailAndPassword(String email, String password);
}
