// dto/CartItemDTO.java
package com.restaurant.food_ordering_system.dto;

public class CartItemDTO {

    //  Response DTO — sent to frontend to display cart 
    private Long   cartItemId;
    private Long   menuItemId;
    private String itemName;
    private String category;
    private Double unitPrice;
    private int    quantity;
    private Double itemTotal;   // unitPrice * quantity

    public CartItemDTO() {}

    public CartItemDTO(Long cartItemId, Long menuItemId, String itemName,
                       String category, Double unitPrice,
                       int quantity, Double itemTotal) {
        this.cartItemId = cartItemId;
        this.menuItemId = menuItemId;
        this.itemName   = itemName;
        this.category   = category;
        this.unitPrice  = unitPrice;
        this.quantity   = quantity;
        this.itemTotal  = itemTotal;
    }

    public Long getCartItemId() { return cartItemId; }
    public void setCartItemId(Long cartItemId) { 
        this.cartItemId = cartItemId; 
    }

    public Long getMenuItemId() { return menuItemId; }
    public void setMenuItemId(Long menuItemId) { 
        this.menuItemId = menuItemId; 
    }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Double getItemTotal() { return itemTotal; }
    public void setItemTotal(Double itemTotal) { this.itemTotal = itemTotal; }
}