
package com.restaurant.food_ordering_system.service.impl;

import com.restaurant.food_ordering_system.entity.MenuItem;
import com.restaurant.food_ordering_system.enums.Category;
import com.restaurant.food_ordering_system.exception.ResourceNotFoundException;
import com.restaurant.food_ordering_system.repository.MenuRepository;
import com.restaurant.food_ordering_system.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuRepository menuRepository;

    // Lambda — filter unavailable items
    @Override
    public List<MenuItem> getAllAvailableItems() {
        return menuRepository.findAll()
                .stream()
                .filter(MenuItem::isAvailable)
                .collect(Collectors.toList());
    }

    //  Lambda — group items by category using Collectors.groupingBy
    // Returns Map<Category, List<MenuItem>> — used for menu page display
    @Override
    public Map<Category, List<MenuItem>> getMenuGroupedByCategory() {
        return menuRepository.findByAvailableTrue()
                .stream()
                .collect(Collectors.groupingBy(MenuItem::getCategory));
    }

    @Override
    public MenuItem getItemById(Long itemId) {
        return menuRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "MenuItem", "itemId", itemId));
    }

    @Override
    public MenuItem addItem(MenuItem menuItem) {
        menuItem.setAvailable(true);   // new items are available by default
        return menuRepository.save(menuItem);
    }

    // Update only changed fields — proper edit implementation 
    @Override
    public MenuItem updateItem(Long itemId, MenuItem updatedItem) {
        MenuItem existing = getItemById(itemId);
        existing.setName(updatedItem.getName());
        existing.setDescription(updatedItem.getDescription());
        existing.setCategory(updatedItem.getCategory());
        existing.setPrice(updatedItem.getPrice());
        existing.setImageUrl(updatedItem.getImageUrl());
        return menuRepository.save(existing);
    }

    // Soft delete — sets available=false, does NOT delete the row
    @Override
    public void deleteItem(Long itemId) {
        MenuItem existing = getItemById(itemId);
        existing.setAvailable(false);
        menuRepository.save(existing);
    }

    // Admin sees ALL items including unavailable ones
    // Lambda — sorted by category then name
    @Override
    public List<MenuItem> getAllItemsForAdmin() {
        return menuRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(MenuItem::getCategory)
                        .thenComparing(MenuItem::getName))
                .collect(Collectors.toList());
    }
}