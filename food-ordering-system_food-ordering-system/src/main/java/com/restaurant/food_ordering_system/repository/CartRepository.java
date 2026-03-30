
package com.restaurant.food_ordering_system.repository;

import com.restaurant.food_ordering_system.entity.CartItem;
import com.restaurant.food_ordering_system.entity.MenuItem;
import com.restaurant.food_ordering_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<CartItem, Long> {

    // Get all cart items for a user
    List<CartItem> findByUser(User user);

    //  Find specific item in user's cart — used when increasing/decreasing quantity
    Optional<CartItem> findByUserAndMenuItem(User user, MenuItem menuItem);

    // Clear entire cart after order is placed (CF-03)
    void deleteByUser(User user);

    // Check if item already in cart
    boolean existsByUserAndMenuItem(User user, MenuItem menuItem);
}