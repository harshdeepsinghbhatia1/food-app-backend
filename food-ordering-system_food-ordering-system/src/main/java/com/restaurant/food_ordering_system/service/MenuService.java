
package com.restaurant.food_ordering_system.service;

import com.restaurant.food_ordering_system.entity.MenuItem;
import com.restaurant.food_ordering_system.enums.Category;
import java.util.List;
import java.util.Map;

public interface MenuService {
    List<MenuItem> getAllAvailableItems();
    Map<Category, List<MenuItem>> getMenuGroupedByCategory();
    MenuItem getItemById(Long itemId);
    MenuItem addItem(MenuItem menuItem);
    MenuItem updateItem(Long itemId, MenuItem updatedItem);
    void deleteItem(Long itemId);                          // soft delete
    List<MenuItem> getAllItemsForAdmin();
}