
package com.restaurant.food_ordering_system.service;

import com.restaurant.food_ordering_system.entity.CartItem;
import java.util.List;

public interface CartService {
    CartItem addToCart(Long userId, Long menuItemId);
    CartItem increaseQuantity(Long userId, Long menuItemId);
    CartItem decreaseQuantity(Long userId, Long menuItemId);
    void removeItem(Long userId, Long menuItemId);
    void clearCart(Long userId);
    List<CartItem> getCartItems(Long userId);
    double getCartTotal(Long userId);
}