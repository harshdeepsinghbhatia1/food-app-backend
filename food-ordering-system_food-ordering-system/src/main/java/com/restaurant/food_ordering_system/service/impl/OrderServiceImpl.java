package com.restaurant.food_ordering_system.service.impl;

import com.restaurant.food_ordering_system.entity.CartItem;
import com.restaurant.food_ordering_system.entity.Order;
import com.restaurant.food_ordering_system.entity.OrderItem;
import com.restaurant.food_ordering_system.entity.User;
import com.restaurant.food_ordering_system.enums.OrderStatus;
import com.restaurant.food_ordering_system.enums.OrderType;
import com.restaurant.food_ordering_system.exception.ResourceNotFoundException;
import com.restaurant.food_ordering_system.repository.CartRepository;
import com.restaurant.food_ordering_system.repository.OrderRepository;
import com.restaurant.food_ordering_system.repository.UserRepository;
import com.restaurant.food_ordering_system.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private UserRepository  userRepository;
    @Autowired private CartRepository  cartRepository;

    @Override
    public Order placeOrder(Long userId, String deliveryAddress) {


        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User", "id", userId));

        List<CartItem> cartItems = cartRepository.findByUser(user);

        if (cartItems.isEmpty()) {
            throw new ResourceNotFoundException("Cart", "userId", userId);
        }

        double total = cartItems.stream()
                .mapToDouble(CartItem::getItemTotal)
                .sum();

        Order order = new Order(user, OrderStatus.PLACED,
                OrderType.DELIVERY, total, deliveryAddress);

        List<OrderItem> orderItems = cartItems.stream()
                .map(c -> new OrderItem(
                        order,
                        c.getMenuItem(),
                        c.getQuantity(),
                        c.getMenuItem().getPrice()))
                .collect(Collectors.toList());

        order.setOrderItems(orderItems);
        Order saved = orderRepository.save(order);

       
        cartRepository.deleteByUser(user);

        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Order getOrderById(Long orderId) {
        return orderRepository.findByIdWithItems(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order", "orderId", orderId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrderHistory(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User", "id", userId));
        return orderRepository.findByUserOrderByPlacedAtDesc(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByPlacedAtDesc();
    }

   
    @Override
    @Transactional(readOnly = true)
    public Page<Order> getAllOrdersPaged(Pageable pageable) {
        return orderRepository.findAllByOrderByPlacedAtDesc(pageable);
    }

    @Override
    public Order advanceOrderStatus(Long orderId) {
        Order order = orderRepository.findByIdWithItems(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order", "orderId", orderId));
        order.advanceStatus();
        return orderRepository.save(order);
    }

    @Override
    public Order cancelOrder(Long orderId) {
        Order order = orderRepository.findByIdWithItems(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order", "orderId", orderId));
        order.cancelOrder();
        return orderRepository.save(order);
    }
}