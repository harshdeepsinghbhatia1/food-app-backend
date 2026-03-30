package com.restaurant.food_ordering_system.entity;

import com.restaurant.food_ordering_system.enums.Category;
import jakarta.persistence.*;

@Entity
@Table(name = "MENU_ITEMS")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "menu_seq")
    @SequenceGenerator(name = "menu_seq", sequenceName = "MENU_ITEMS_SEQ", allocationSize = 1)
    @Column(name = "ITEM_ID")
    private Long itemId;

    @Column(name = "NAME", nullable = false, length = 100)
    private String name;

    @Column(name = "DESCRIPTION", length = 255)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "CATEGORY", nullable = false)
    private Category category;

    @Column(name = "PRICE", nullable = false)
    private Double price;

    @Column(name = "IS_AVAILABLE", nullable = false)
    private Boolean available;

    // NEW — store image URL
    @Column(name = "IMAGE_URL", length = 500)
    private String imageUrl;

    public MenuItem() {}

    public MenuItem(Long itemId, String name, String description,
                    Category category, Double price, Boolean available) {
        this.itemId      = itemId;
        this.name        = name;
        this.description = description;
        this.category    = category;
        this.price       = price;
        this.available   = available;
    }

    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Boolean isAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}