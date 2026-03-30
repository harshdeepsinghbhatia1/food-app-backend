package com.restaurant.food_ordering_system.repository;

import com.restaurant.food_ordering_system.entity.MenuItem;
import com.restaurant.food_ordering_system.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MenuRepository extends JpaRepository<MenuItem, Long> {

    //  Your original query — but field is now "available" not "isAvailable"
    List<MenuItem> findByAvailableTrue();

    // Get all available items by category — used for grouped menu display
    List<MenuItem> findByCategoryAndAvailableTrue(Category category);

    // Search by name (case-insensitive) — useful for admin menu management
    List<MenuItem> findByNameContainingIgnoreCase(String name);

    // Custom JPQL — get all items grouped by category (only available ones)
    @Query("SELECT m FROM MenuItem m WHERE m.available = true ORDER BY m.category, m.name")
    List<MenuItem> findAllAvailableGroupedByCategory();

    //Check if item name already exists — prevent duplicate menu items
    boolean existsByNameIgnoreCase(String name);

    //Find by category for admin (includes unavailable items)
    List<MenuItem> findByCategory(Category category);
}
