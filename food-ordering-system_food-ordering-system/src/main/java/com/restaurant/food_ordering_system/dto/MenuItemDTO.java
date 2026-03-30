package com.restaurant.food_ordering_system.dto;

public class MenuItemDTO {

    private Long    itemId;
    private String  name;
    private String  description;
    private String  category;
    private Double  price;
    private Boolean available;
    private String  imageUrl;  // NEW

    public MenuItemDTO() {}

    public MenuItemDTO(Long itemId, String name, String description,
                       String category, Double price, Boolean available,
                       String imageUrl) {
        this.itemId      = itemId;
        this.name        = name;
        this.description = description;
        this.category    = category;
        this.price       = price;
        this.available   = available;
        this.imageUrl    = imageUrl;
    }

    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Boolean isAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}