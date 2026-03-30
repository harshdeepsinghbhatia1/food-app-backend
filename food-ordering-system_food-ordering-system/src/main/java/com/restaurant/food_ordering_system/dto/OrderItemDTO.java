// dto/OrderItemDTO.java
package com.restaurant.food_ordering_system.dto;

public class OrderItemDTO {

    //  Nested inside OrderResponseDTO — represents one item in an order
    private Long   orderItemId;
    private Long   menuItemId;
    private String itemName;
    private int    quantity;
    private Double unitPrice;
    private Double itemTotal;   // unitPrice * quantity

    public OrderItemDTO() {}

    public OrderItemDTO(Long orderItemId, Long menuItemId, String itemName,
                        int quantity, Double unitPrice, Double itemTotal) {
        this.orderItemId = orderItemId;
        this.menuItemId  = menuItemId;
        this.itemName    = itemName;
        this.quantity    = quantity;
        this.unitPrice   = unitPrice;
        this.itemTotal   = itemTotal;
    }

    public Long getOrderItemId() { return orderItemId; }
    public void setOrderItemId(Long orderItemId) { 
        this.orderItemId = orderItemId; 
    }

    public Long getMenuItemId() { return menuItemId; }
    public void setMenuItemId(Long menuItemId) { 
        this.menuItemId = menuItemId; 
    }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }

    public Double getItemTotal() { return itemTotal; }
    public void setItemTotal(Double itemTotal) { this.itemTotal = itemTotal; }
}