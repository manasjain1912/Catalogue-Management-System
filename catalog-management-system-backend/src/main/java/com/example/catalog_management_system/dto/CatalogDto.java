package com.example.catalog_management_system.dto;

import lombok.Data;

import java.time.LocalDate;
@Data
public class CatalogDto {
    private Long id;

    private String name;

    private LocalDate activeDate;

    private Integer totalItems;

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

    public LocalDate getActiveDate() {
        return activeDate;
    }

    public void setActiveDate(LocalDate activeDate) {
        this.activeDate = activeDate;
    }

    public Integer getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }
}
// DTO for Catalog, encapsulating details like ID, name, active date, and total items.
