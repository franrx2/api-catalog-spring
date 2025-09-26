package com.francisco.catalog;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Item {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 100)
    private String name;

    @Size(max = 255)
    private String description;

    @PositiveOrZero
    private Double price;

    public Item() {}
    public Item(String name, String description, Double price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
