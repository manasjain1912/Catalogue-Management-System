package com.example.catalog_management_system.repository;


import com.example.catalog_management_system.entity.Catalog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CatalogRepository extends JpaRepository<Catalog,Long> {


    List<Catalog> findAllByNameContainingAndIsDeletedFalse(String name);

    List<Catalog> findAllByIsDeletedFalse();

    List<Catalog> findAllByIsDeletedTrue();

    List<Catalog> findAllByNameContainingAndIsDeletedTrue(String name);

    Optional<Catalog> findByNameAndIsDeletedFalse(String name);
}
