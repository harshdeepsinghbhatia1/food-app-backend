
package com.restaurant.food_ordering_system.service;

import com.restaurant.food_ordering_system.entity.User;

public interface UserService {
    User register(User user);
    User login(String email, String password);
    User getUserById(Long userId);
    User getUserByEmail(String email);
}