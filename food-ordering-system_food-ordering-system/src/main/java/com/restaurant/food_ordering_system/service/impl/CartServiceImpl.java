
package com.restaurant.food_ordering_system.service.impl;

import com.restaurant.food_ordering_system.entity.CartItem;
import com.restaurant.food_ordering_system.entity.MenuItem;
import com.restaurant.food_ordering_system.entity.User;
import com.restaurant.food_ordering_system.exception.ResourceNotFoundException;
import com.restaurant.food_ordering_system.repository.CartRepository;
import com.restaurant.food_ordering_system.service.CartService;
import com.restaurant.food_ordering_system.service.MenuService;
import com.restaurant.food_ordering_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private MenuService menuService;

    // Add item — if already in cart, just increase quantity
    @Override
    public CartItem addToCart(Long userId, Long menuItemId) {
        User user = userService.getUserById(userId);
        MenuItem menuItem = menuService.getItemById(menuItemId);

        // Guard — can't add unavailable item to cart
        if (!menuItem.isAvailable()) {
            throw new IllegalArgumentException(
                "Item is not available: " + menuItem.getName());
        }

        Optional<CartItem> existing =
            cartRepository.findByUserAndMenuItem(user, menuItem);

        if (existing.isPresent()) {
            // Item already in cart — increase quantity
            CartItem cartItem = existing.get();
            cartItem.setQuantity(cartItem.getQuantity() + 1);
            return cartRepository.save(cartItem);
        }

        // New cart item
        return cartRepository.save(new CartItem(user, menuItem, 1));
    }

    @Override
    public CartItem increaseQuantity(Long userId, Long menuItemId) {
        return addToCart(userId, menuItemId);
    }

    @Override
    @Transactional
    public CartItem decreaseQuantity(Long userId, Long menuItemId) {
        User user = userService.getUserById(userId);
        MenuItem menuItem = menuService.getItemById(menuItemId);

        CartItem cartItem = cartRepository.findByUserAndMenuItem(user, menuItem)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "CartItem", "menuItemId", menuItemId));

        if (cartItem.getQuantity() <= 1) {
            // Quantity hits 0 — remove item entirely
            cartRepository.delete(cartItem);
            return null;
        }

        cartItem.setQuantity(cartItem.getQuantity() - 1);
        return cartRepository.save(cartItem);
    }

    @Override
    @Transactional
    public void removeItem(Long userId, Long menuItemId) {
        User user = userService.getUserById(userId);
        MenuItem menuItem = menuService.getItemById(menuItemId);

        CartItem cartItem = cartRepository.findByUserAndMenuItem(user, menuItem)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "CartItem", "menuItemId", menuItemId));

        cartRepository.delete(cartItem);
    }

    @Override
    @Transactional
    public void clearCart(Long userId) {
        User user = userService.getUserById(userId);
        cartRepository.deleteByUser(user);
    }

    @Override
    public List<CartItem> getCartItems(Long userId) {
        User user = userService.getUserById(userId);
        return cartRepository.findByUser(user);
    }

    // Lambda — sum all item totals using stream + mapToDouble
    @Override
    public double getCartTotal(Long userId) {
        return getCartItems(userId)
                .stream()
                .mapToDouble(CartItem::getItemTotal)
                .sum();
    }
}