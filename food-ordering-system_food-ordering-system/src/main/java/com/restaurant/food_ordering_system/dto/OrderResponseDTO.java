
package com.restaurant.food_ordering_system.dto;

import java.time.LocalDateTime;
import java.util.List;

public class OrderResponseDTO {

    // Response DTO — sent to frontend for order confirmation,
    //    order history and REST API response 
    private Long            orderId;
    private String          customerName;
    private String          orderType;
    private String          deliveryAddress;
    private String          orderStatus;
    private List<OrderItemDTO> items;
    private Double          orderTotal;
    private LocalDateTime   placedAt;
    private LocalDateTime   updatedAt;

    public OrderResponseDTO() {}

    public OrderResponseDTO(Long orderId, String customerName,
                            String orderType, String deliveryAddress,
                            String orderStatus, List<OrderItemDTO> items,
                            Double orderTotal, LocalDateTime placedAt,
                            LocalDateTime updatedAt) {
        this.orderId         = orderId;
        this.customerName    = customerName;
        this.orderType       = orderType;
        this.deliveryAddress = deliveryAddress;
        this.orderStatus     = orderStatus;
        this.items           = items;
        this.orderTotal      = orderTotal;
        this.placedAt        = placedAt;
        this.updatedAt       = updatedAt;
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { 
        this.customerName = customerName; 
    }

    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { 
        this.orderType = orderType; 
    }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { 
        this.deliveryAddress = deliveryAddress; 
    }

    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { 
        this.orderStatus = orderStatus; 
    }

    public List<OrderItemDTO> getItems() { return items; }
    public void setItems(List<OrderItemDTO> items) { this.items = items; }

    public Double getOrderTotal() { return orderTotal; }
    public void setOrderTotal(Double orderTotal) { 
        this.orderTotal = orderTotal; 
    }

    public LocalDateTime getPlacedAt() { return placedAt; }
    public void setPlacedAt(LocalDateTime placedAt) { 
        this.placedAt = placedAt; 
    }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { 
        this.updatedAt = updatedAt; 
    }
}
