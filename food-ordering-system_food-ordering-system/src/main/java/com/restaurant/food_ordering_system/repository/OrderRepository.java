package com.restaurant.food_ordering_system.repository;

import com.restaurant.food_ordering_system.entity.Order;
import com.restaurant.food_ordering_system.entity.User;
import com.restaurant.food_ordering_system.enums.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserOrderByPlacedAtDesc(User user);


    List<Order> findAllByOrderByPlacedAtDesc();

 
    Page<Order> findAllByOrderByPlacedAtDesc(Pageable pageable);

   
    List<Order> findByOrderStatus(OrderStatus orderStatus);

    
    @Query("SELECT o FROM Order o JOIN FETCH o.orderItems oi JOIN FETCH oi.menuItem WHERE o.orderId = :orderId")
    java.util.Optional<Order> findByIdWithItems(Long orderId);
}