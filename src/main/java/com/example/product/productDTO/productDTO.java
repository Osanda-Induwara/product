package com.example.product.productDTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class productDTO {
    
    @NotBlank(message = "Product name must not be blank")
    private String name;

    @NotBlank(message = "Category must not be blank")
    private String category;

    @Min(value = 0, message = "Price must be non-negative")
    private double price;

    @Min(value = 0, message = "Quantity must be non-negative")
    private int quantity;

    public productDTO() {
    }
    public productDTO(String name, String category, double price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    
}
