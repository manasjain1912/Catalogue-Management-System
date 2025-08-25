package com.example.catalog_management_system.dto;

import jakarta.persistence.Lob;
import lombok.Data;

@Data
public class ProductDto {
    private Long id;
    private String category;
    private Long catalogId;

    public Long getCatalogId() {
        return catalogId;
    }

    public void setCatalogId(Long catalogId) {
        this.catalogId = catalogId;
    }
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private String name;

    private Long price;

    private String description;

}
// DTO for Product, containing fields for ID, category, catalog ID, name, price, and description.
