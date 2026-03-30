// service/impl/UserServiceImpl.java
package com.restaurant.food_ordering_system.service.impl;

import com.restaurant.food_ordering_system.dto.UserDTO;
import com.restaurant.food_ordering_system.entity.User;
import com.restaurant.food_ordering_system.exception.ResourceNotFoundException;
import com.restaurant.food_ordering_system.repository.UserRepository;
import com.restaurant.food_ordering_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User register(User user) {

        String email = user.getEmail();
        // ↑ user.getEmail() not userDTO.getEmail()

        // Null or empty check
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Email cannot be empty");
        }

        // Must contain @
        if (!email.contains("@")) {
            throw new IllegalArgumentException(
                "Invalid email format: " +
                "email must contain @");
        }

        // Must have characters before @
        if (email.indexOf("@") == 0) {
            throw new IllegalArgumentException(
                "Invalid email format: " +
                "email must have characters before @");
        }

        // Must have characters after @
        if (email.indexOf("@") == email.length() - 1) {
            throw new IllegalArgumentException(
                "Invalid email format: " +
                "email must have domain after @");
        }

        // Duplicate check
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                "Email already registered: " + email);
        }

        return userRepository.save(user);
        // ↑ save(user) not save(DTOMapper...)
    }
   

    // ✅ Login validation — email + password check
    @Override

    public User login(String email, String password) {

        // Null or empty check
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Email cannot be empty");
        }

        // Must contain @
        if (!email.contains("@")) {
            throw new IllegalArgumentException(
                "Invalid email format: " +
                "email must contain @");
        }

        // Must have characters before @
        if (email.indexOf("@") == 0) {
            throw new IllegalArgumentException(
                "Invalid email format: " +
                "email must have characters before @");
        }

        // Must have characters after @
        if (email.indexOf("@") == email.length() - 1) {
            throw new IllegalArgumentException(
                "Invalid email format: " +
                "email must have domain after @");
        }

        // Find user by email
        User user = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "User", "email", email));

        // Check password
        if (!user.getPassword().equals(password)) {
            throw new IllegalArgumentException(
                "Invalid password");
        }

        return user;
    }
    @Override
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "User", "userId", userId));
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "User", "email", email));
    }
}