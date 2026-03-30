
package com.restaurant.food_ordering_system.controller;

import com.restaurant.food_ordering_system.dto.DTOMapper;
import com.restaurant.food_ordering_system.dto.MenuItemDTO;
import com.restaurant.food_ordering_system.entity.MenuItem;
import com.restaurant.food_ordering_system.enums.Category;
import com.restaurant.food_ordering_system.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "http://localhost:3000")
public class MenuController {

    @Autowired
    private MenuService menuService;

    
    // GET /api/menu
    @GetMapping
    public ResponseEntity<Map<String, List<MenuItemDTO>>> getMenu() {

       
        Map<String, List<MenuItemDTO>> groupedMenu = menuService
                .getMenuGroupedByCategory()
                .entrySet()
                .stream()
                .collect(Collectors.toMap(
                        entry -> entry.getKey().name(),
                        entry -> entry.getValue()
                                      .stream()
                                      .map(DTOMapper::toMenuItemDTO)
                                      .collect(Collectors.toList())
                ));

        return new ResponseEntity<>(groupedMenu, HttpStatus.OK);
    }

   
    @GetMapping("/{itemId}")
    public ResponseEntity<MenuItemDTO> getItemById(
            @PathVariable Long itemId) {

        MenuItem menuItem = menuService.getItemById(itemId);
        return new ResponseEntity<>(
            DTOMapper.toMenuItemDTO(menuItem), HttpStatus.OK);
    }

   
    // GET /api/menu/admin/all
    @GetMapping("/admin/all")
    public ResponseEntity<List<MenuItemDTO>> getAllItemsForAdmin() {

        List<MenuItemDTO> items = menuService.getAllItemsForAdmin()
                .stream()
                .map(DTOMapper::toMenuItemDTO)
                .collect(Collectors.toList());

        return new ResponseEntity<>(items, HttpStatus.OK);
    }

  
    // POST /api/menu/admin
    @PostMapping("/admin")
    public ResponseEntity<MenuItemDTO> addItem(
            @RequestBody MenuItemDTO menuItemDTO) {

        MenuItem menuItem = new MenuItem();
        menuItem.setName(menuItemDTO.getName());
        menuItem.setDescription(menuItemDTO.getDescription());
        menuItem.setCategory(Category.valueOf(
            menuItemDTO.getCategory().toUpperCase()));
        menuItem.setPrice(menuItemDTO.getPrice());
        menuItem.setImageUrl(menuItemDTO.getImageUrl());   // NEW

        MenuItem saved = menuService.addItem(menuItem);
        return new ResponseEntity<>(
            DTOMapper.toMenuItemDTO(saved), HttpStatus.CREATED);
    }
    
    // PUT /api/menu/admin/{itemId}
    @PutMapping("/admin/{itemId}")
    public ResponseEntity<MenuItemDTO> updateItem(
            @PathVariable Long itemId,
            @RequestBody MenuItemDTO menuItemDTO) {

        MenuItem updatedItem = new MenuItem();
        updatedItem.setName(menuItemDTO.getName());
        updatedItem.setDescription(menuItemDTO.getDescription());
        updatedItem.setCategory(Category.valueOf(
            menuItemDTO.getCategory().toUpperCase()));
        updatedItem.setPrice(menuItemDTO.getPrice());
        updatedItem.setImageUrl(menuItemDTO.getImageUrl());   // NEW

        MenuItem saved = menuService.updateItem(itemId, updatedItem);
        return new ResponseEntity<>(
            DTOMapper.toMenuItemDTO(saved), HttpStatus.OK);
    }
    
    // DELETE /api/menu/admin/{itemId}
    @DeleteMapping("/admin/{itemId}")
    public ResponseEntity<Map<String, String>> deleteItem(
            @PathVariable Long itemId) {

        menuService.deleteItem(itemId);

        return new ResponseEntity<>(
            Map.of("message", "Item marked as unavailable successfully"),
            HttpStatus.OK);
    }
}