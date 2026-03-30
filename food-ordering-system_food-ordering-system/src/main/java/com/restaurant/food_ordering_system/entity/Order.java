package com.restaurant.food_ordering_system.entity;

import com.restaurant.food_ordering_system.enums.OrderStatus;
import com.restaurant.food_ordering_system.enums.OrderType;
import com.restaurant.food_ordering_system.exception.InvalidOrderStatusException;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ORDERS")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "order_seq")
    @SequenceGenerator(name = "order_seq", sequenceName = "ORDERS_SEQ", allocationSize = 1)
    @Column(name = "ORDER_ID")
    private Long orderId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "ORDER_STATUS", nullable = false)
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "ORDER_TYPE", nullable = false)
    private OrderType orderType;

    @Column(name = "TOTAL_AMOUNT", nullable = false)
    private Double totalAmount;

    @Column(name = "PLACED_AT", nullable = false)
    private LocalDateTime placedAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "DELIVERY_ADDRESS")
    private String deliveryAddress;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, 
               fetch = FetchType.LAZY, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    // ─── Constructors ────────────────────────────────────────────────────────

    public Order() {}

    public Order(User user, OrderStatus orderStatus, OrderType orderType,
                 Double totalAmount, String deliveryAddress) {
        this.user            = user;
        this.orderStatus     = orderStatus;
        this.orderType       = orderType;
        this.totalAmount     = totalAmount;
        this.deliveryAddress = deliveryAddress;
        this.placedAt        = LocalDateTime.now();
    }

   

    /**
     * Advances the order to its next valid status.
     * PLACED → PREPARING → READY → DELIVERED
     * Throws InvalidOrderStatusException for invalid transitions.
     */
    public void advanceStatus() {
        switch (this.orderStatus) {
            case PLACED    -> this.orderStatus = OrderStatus.PREPARING;
            case PREPARING -> this.orderStatus = OrderStatus.READY;
            case READY     -> this.orderStatus = OrderStatus.DELIVERED;
            default -> throw new InvalidOrderStatusException(
                this.orderStatus.name(), "next status"
            );
        }
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Cancels the order.
     * Only allowed from PLACED, PREPARING, or READY.
     * Throws InvalidOrderStatusException if already DELIVERED or CANCELLED.
     */
    public void cancelOrder() {
        if (this.orderStatus == OrderStatus.DELIVERED ||
            this.orderStatus == OrderStatus.CANCELLED) {
            throw new InvalidOrderStatusException(
                "Cannot cancel order with status: " + this.orderStatus
            );
        }
        this.orderStatus = OrderStatus.CANCELLED;
        this.updatedAt   = LocalDateTime.now();
    }

 

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public OrderStatus getOrderStatus() { return orderStatus; }
    public void setOrderStatus(OrderStatus orderStatus) { 
        this.orderStatus = orderStatus; 
    }

    public OrderType getOrderType() { return orderType; }
    public void setOrderType(OrderType orderType) { 
        this.orderType = orderType; 
    }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { 
        this.totalAmount = totalAmount; 
    }

    public LocalDateTime getPlacedAt() { return placedAt; }
    public void setPlacedAt(LocalDateTime placedAt) { 
        this.placedAt = placedAt; 
    }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { 
        this.updatedAt = updatedAt; 
    }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { 
        this.deliveryAddress = deliveryAddress; 
    }

    public List<OrderItem> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItem> orderItems) { 
        this.orderItems = orderItems; 
    }
}
