// ✅ OrderItemRepository.java
package com.restaurant.food_ordering_system.repository;

import com.restaurant.food_ordering_system.entity.Order;
import com.restaurant.food_ordering_system.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    //  Get all items for a specific order
    List<OrderItem> findByOrder(Order order);
}
