package com.hcl.ecommerce_backend.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import jakarta.persistence.Column;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "product title is required")
    private String title;

    @NotNull(message = "price is required")
    @DecimalMin(value = "0.0", message = "price cannot be negative")
    private Double price;

    @NotBlank(message = "description is required")
    @Column(columnDefinition = "TEXT")
    private String description;

    @NotBlank(message = "category is required")
    private String category;

    @NotBlank(message = "image is required")
    private String image;

    @NotNull(message = "rating is required")
    @Valid
    @Embedded
    private Rating rating;

    public Product() {
    }

    public Product(Integer id, String title, Double price,
                   String description, String category,
                   String image, Rating rating) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.description = description;
        this.category = category;
        this.image = image;
        this.rating = rating;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Rating getRating() {
        return rating;
    }

    public void setRating(Rating rating) {
        this.rating = rating;
    }
}
