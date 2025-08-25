package com.example.catalog_management_system.entity;

import com.example.catalog_management_system.dto.CatalogDto;
import com.example.catalog_management_system.dto.ProductDto;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name="catalog")
@Data
public class Catalog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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

    private String name;

    private LocalDate activeDate;

    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean deleted) {
        isDeleted = deleted;
    }

    private Integer totalItems;
    @Column(name = "is_deleted")
    private Boolean isDeleted = false;
    public CatalogDto getDto() {
        CatalogDto catalogDto= new CatalogDto();

        catalogDto.setId(id);
        catalogDto.setName(name);
        catalogDto.setActiveDate(activeDate);
        catalogDto.setTotalItems(totalItems);
        return catalogDto;

    }
}
// Catalog entity represents the catalog table,  ID, name, active date, total items, and a flag for deletion status.
// getDto()  converts catalog entity data to CatalogDto.
