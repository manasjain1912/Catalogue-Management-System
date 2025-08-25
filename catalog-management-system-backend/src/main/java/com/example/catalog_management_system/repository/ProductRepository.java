package com.example.catalog_management_system.repository;

import com.example.catalog_management_system.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    List<Product> findAllByNameContaining(String title);


@Query("SELECT p FROM Product p WHERE p.isDeleted = false AND p.catalog.isDeleted = false")
    List<Product> findAllByIsDeletedFalse(); // Fetch non-deleted products

    List<Product> findAllByNameContainingAndIsDeletedFalse(String name); // Fetch non-deleted products by name
    List<Product> findAllByCatalogIdAndIsDeletedFalse(Long catalogId); // Fetch non-deleted products by catalog ID

}
