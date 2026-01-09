
package com.shopdoor.repository;

import com.shopdoor.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Object findByEmailIgnoreCase(String lowerCase);
}
