
package com.restaurant.food_ordering_system.controller;

import com.restaurant.food_ordering_system.dto.CartItemDTO;
import com.restaurant.food_ordering_system.dto.DTOMapper;
import com.restaurant.food_ordering_system.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    @Autowired
    private CartService cartService;

    
    // GET /api/cart/{userId}
    @GetMapping("/{userId}")
    public ResponseEntity<Map<String, Object>> getCart(
            @PathVariable Long userId) {

      
        List<CartItemDTO> cartItems = cartService.getCartItems(userId)
                .stream()
                .map(DTOMapper::toCartItemDTO)
                .collect(Collectors.toList());

        double grandTotal = cartService.getCartTotal(userId);

        return new ResponseEntity<>(
            Map.of(
                "cartItems",  cartItems,
                "grandTotal", grandTotal
            ),
            HttpStatus.OK
        );
    }


    // POST /api/cart/{userId}/add/{menuItemId}
    @PostMapping("/{userId}/add/{menuItemId}")
    public ResponseEntity<CartItemDTO> addToCart(
            @PathVariable Long userId,
            @PathVariable Long menuItemId) {

        return new ResponseEntity<>(
            DTOMapper.toCartItemDTO(
                cartService.addToCart(userId, menuItemId)),
            HttpStatus.CREATED
        );
    }

   
    
    @PutMapping("/{userId}/increase/{menuItemId}")
    public ResponseEntity<CartItemDTO> increaseQuantity(
            @PathVariable Long userId,
            @PathVariable Long menuItemId) {

        return new ResponseEntity<>(
            DTOMapper.toCartItemDTO(
                cartService.increaseQuantity(userId, menuItemId)),
            HttpStatus.OK
        );
    }

   
    // PUT /api/cart/{userId}/decrease/{menuItemId}
    @PutMapping("/{userId}/decrease/{menuItemId}")
    public ResponseEntity<Map<String, Object>> decreaseQuantity(
            @PathVariable Long userId,
            @PathVariable Long menuItemId) {

        var result = cartService.decreaseQuantity(userId, menuItemId);

        
        if (result == null) {
            return new ResponseEntity<>(
                Map.of("message", "Item removed from cart"),
                HttpStatus.OK
            );
        }

        return new ResponseEntity<>(
            Map.of("cartItem", DTOMapper.toCartItemDTO(result)),
            HttpStatus.OK
        );
    }

    
    // DELETE /api/cart/{userId}/remove/{menuItemId}
    @DeleteMapping("/{userId}/remove/{menuItemId}")
    public ResponseEntity<Map<String, String>> removeItem(
            @PathVariable Long userId,
            @PathVariable Long menuItemId) {

        cartService.removeItem(userId, menuItemId);
        return new ResponseEntity<>(
            Map.of("message", "Item removed from cart successfully"),
            HttpStatus.OK
        );
    }

  
    // DELETE /api/cart/{userId}/clear
    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<Map<String, String>> clearCart(
            @PathVariable Long userId) {

        cartService.clearCart(userId);
        return new ResponseEntity<>(
            Map.of("message", "Cart cleared successfully"),
            HttpStatus.OK
        );
    }
}