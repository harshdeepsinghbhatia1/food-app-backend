package com.restaurant.food_ordering_system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "CART_ITEMS")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cart_seq")
    @SequenceGenerator(name = "cart_seq", sequenceName = "CART_ITEMS_SEQ", allocationSize = 1)
    @Column(name = "CART_ITEM_ID")
    private Long id;

 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ITEM_ID", nullable = false)
    private MenuItem menuItem;

    @Column(name = "QUANTITY", nullable = false)
    private Integer quantity;

    public CartItem() {}

    public CartItem(User user, MenuItem menuItem, Integer quantity) {
        this.user = user;
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public MenuItem getMenuItem() { return menuItem; }
    public void setMenuItem(MenuItem menuItem) { this.menuItem = menuItem; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    
    public Double getItemTotal() {
        return menuItem.getPrice() * quantity;
    }
}
