
package com.restaurant.food_ordering_system.dto;

public class OrderRequestDTO {

    //  Request DTO — frontend sends this when placing an order 
    private Long   userId;
    private String deliveryAddress;

    public OrderRequestDTO() {}

    public OrderRequestDTO(Long userId, String deliveryAddress) {
        this.userId          = userId;
        this.deliveryAddress = deliveryAddress;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { 
        this.deliveryAddress = deliveryAddress; 
    }
}