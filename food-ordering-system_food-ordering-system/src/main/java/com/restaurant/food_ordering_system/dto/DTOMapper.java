
package com.restaurant.food_ordering_system.dto;

import com.restaurant.food_ordering_system.entity.*;
import com.restaurant.food_ordering_system.enums.Role;
import java.util.List;
import java.util.stream.Collectors;

public class DTOMapper {

    // CartItem entity → CartItemDTO
    public static CartItemDTO toCartItemDTO(CartItem cartItem) {
        return new CartItemDTO(
            cartItem.getId(),
            cartItem.getMenuItem().getItemId(),
            cartItem.getMenuItem().getName(),
            cartItem.getMenuItem().getCategory().name(),
            cartItem.getMenuItem().getPrice(),
            cartItem.getQuantity(),
            cartItem.getItemTotal()
        );
    }

    //  OrderItem entity → OrderItemDTO
    public static OrderItemDTO toOrderItemDTO(OrderItem orderItem) {
        return new OrderItemDTO(
            orderItem.getOrderItemId(),
            orderItem.getMenuItem().getItemId(),
            orderItem.getMenuItem().getName(),
            orderItem.getQuantity(),
            orderItem.getUnitPrice(),
            orderItem.getItemTotal()
        );
    }

    //  Order entity → OrderResponseDTO
 
    public static OrderResponseDTO toOrderResponseDTO(Order order) {
        List<OrderItemDTO> itemDTOs = order.getOrderItems()
                .stream()
                .map(DTOMapper::toOrderItemDTO)
                .collect(Collectors.toList());

        return new OrderResponseDTO(
            order.getOrderId(),
            order.getUser().getName(),
            order.getOrderType().name(),
            order.getDeliveryAddress(),
            order.getOrderStatus().name(),
            itemDTOs,
            order.getTotalAmount(),
            order.getPlacedAt(),
            order.getUpdatedAt()
        );
    }

    //  UserDTO → User entity 
    public static User toUserEntity(UserDTO userDTO) {
        return new User(
            userDTO.getName(),
            userDTO.getEmail(),
            userDTO.getPassword(),
            Role.valueOf(userDTO.getRole().toUpperCase()),
            userDTO.getPhone(),
            userDTO.getAddress()
        );
    }

    //  MenuItem entity → MenuItemDTO
    public static MenuItemDTO toMenuItemDTO(MenuItem menuItem) {
    	    return new MenuItemDTO(
    	        menuItem.getItemId(),
    	        menuItem.getName(),
    	        menuItem.getDescription(),
    	        menuItem.getCategory().name(),
    	        menuItem.getPrice(),
    	        menuItem.isAvailable(),
    	        menuItem.getImageUrl()   // NEW
    	);
    	}
    	
    }
