// ✅ UserRepository.java
package com.restaurant.food_ordering_system.repository;

import com.restaurant.food_ordering_system.entity.User;
import com.restaurant.food_ordering_system.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Login uses email — must be findByEmail
    Optional<User> findByEmail(String email);

    // Check duplicate email on registration
    boolean existsByEmail(String email);

    // Find all customers or all admins
    List<User> findByRole(Role role);
}