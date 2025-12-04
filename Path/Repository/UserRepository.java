package com.LearningPath.Learning.Path.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.LearningPath.Learning.Path.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
