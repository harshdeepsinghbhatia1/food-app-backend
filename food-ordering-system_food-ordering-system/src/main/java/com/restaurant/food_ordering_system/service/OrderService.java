package com.restaurant.food_ordering_system.service;

import com.restaurant.food_ordering_system.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface OrderService {

    Order placeOrder(Long userId, String deliveryAddress);

    Order getOrderById(Long orderId);

    List<Order> getOrderHistory(Long userId);


    List<Order> getAllOrders();

    
    Page<Order> getAllOrdersPaged(Pageable pageable);

    Order advanceOrderStatus(Long orderId);

    Order cancelOrder(Long orderId);
}