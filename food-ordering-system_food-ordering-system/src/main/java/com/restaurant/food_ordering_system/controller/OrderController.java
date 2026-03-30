package com.restaurant.food_ordering_system.controller;

import com.restaurant.food_ordering_system.dto.DTOMapper;
import com.restaurant.food_ordering_system.dto.OrderRequestDTO;
import com.restaurant.food_ordering_system.dto.OrderResponseDTO;
import com.restaurant.food_ordering_system.entity.Order;
import com.restaurant.food_ordering_system.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<OrderResponseDTO> placeOrder(
            @RequestBody OrderRequestDTO orderRequestDTO) {
        Order order = orderService.placeOrder(
                orderRequestDTO.getUserId(),
                orderRequestDTO.getDeliveryAddress());
        return new ResponseEntity<>(
                DTOMapper.toOrderResponseDTO(order), HttpStatus.CREATED);
    }

    @GetMapping("/{orderId}/status")
    public ResponseEntity<OrderResponseDTO> getOrderStatus(
            @PathVariable Long orderId) {
        Order order = orderService.getOrderById(orderId);
        return new ResponseEntity<>(
                DTOMapper.toOrderResponseDTO(order), HttpStatus.OK);
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<List<OrderResponseDTO>> getOrderHistory(
            @PathVariable Long userId) {
        List<OrderResponseDTO> orders = orderService
                .getOrderHistory(userId).stream()
                .map(DTOMapper::toOrderResponseDTO)
                .collect(Collectors.toList());
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    // existing endpoint — kept untouched
    @GetMapping("/admin/all")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
        List<OrderResponseDTO> orders = orderService.getAllOrders()
                .stream()
                .map(DTOMapper::toOrderResponseDTO)
                .collect(Collectors.toList());
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    
    @GetMapping("/admin/paged")
    public ResponseEntity<Map<String, Object>> getAllOrdersPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(
                page, size, Sort.by("placedAt").descending());

        Page<Order> orderPage = orderService.getAllOrdersPaged(pageable);

        List<OrderResponseDTO> dtos = orderPage.getContent().stream()
                .map(DTOMapper::toOrderResponseDTO)
                .collect(Collectors.toList());

        Map<String, Object> response = new HashMap<>();
        response.put("orders",      dtos);
        response.put("currentPage", orderPage.getNumber());
        response.put("totalOrders", orderPage.getTotalElements());
        response.put("totalPages",  orderPage.getTotalPages());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/admin/{orderId}/advance")
    public ResponseEntity<OrderResponseDTO> advanceOrderStatus(
            @PathVariable Long orderId) {
        Order order = orderService.advanceOrderStatus(orderId);
        return new ResponseEntity<>(
                DTOMapper.toOrderResponseDTO(order), HttpStatus.OK);
    }

    @PutMapping("/admin/{orderId}/cancel")
    public ResponseEntity<OrderResponseDTO> cancelOrder(
            @PathVariable Long orderId) {
        Order order = orderService.cancelOrder(orderId);
        return new ResponseEntity<>(
                DTOMapper.toOrderResponseDTO(order), HttpStatus.OK);
    }
}