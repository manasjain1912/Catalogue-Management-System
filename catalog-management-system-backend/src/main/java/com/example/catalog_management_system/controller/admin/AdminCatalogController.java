package com.example.catalog_management_system.controller.admin;


import com.example.catalog_management_system.dto.CatalogDto;
import com.example.catalog_management_system.entity.Catalog;
import com.example.catalog_management_system.services.admin.catalog.CatalogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminCatalogController {

    private final CatalogService catalogService;
    private static final Logger logger = LoggerFactory.getLogger(AdminCatalogController.class);

    public AdminCatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }


    @PostMapping("catalog")
    public ResponseEntity<Catalog> createCatalog(@RequestBody CatalogDto catalogDto){
        logger.info("Request received to create catalog with name: {}", catalogDto.getName());

        Catalog catalog=catalogService.createcatalog(catalogDto);
        logger.info("Catalog created successfully with ID: {}", catalog.getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(catalog);
    }

    @GetMapping("catalogs")
    public ResponseEntity<List<Catalog>> getAllCatalogs(){
        logger.info("Request received to fetch all catalogs");
        List<Catalog> catalogs = catalogService.getAllCatalogs();
        logger.info("Fetched {} catalogs", catalogs.size());
        return ResponseEntity.ok(catalogs);


    }

    @GetMapping("/search/catalog/{name}")
    public ResponseEntity<List<CatalogDto>> getAllCatalogByName(@PathVariable String name) {
        logger.info("Request received to search catalogs by name: {}", name);

        List<CatalogDto> catalogDtos = catalogService.getAllCatalogByName(name);
        logger.info("Found {} catalogs matching name: {}", catalogDtos.size(), name);

        return ResponseEntity.ok(catalogDtos);
    }

    @DeleteMapping("/catalog/{catalogId}")
    public ResponseEntity<Void> deleteCatalog(@PathVariable Long catalogId){
        logger.info("Request received to delete catalog with ID: {}", catalogId);

        boolean deleted= catalogService.deleteCatalog(catalogId);
        if(deleted){
            logger.info("Catalog with ID: {} deleted successfully", catalogId);

            return ResponseEntity.noContent().build();
        }else {
            logger.warn("Catalog with ID: {} not found", catalogId);
            return ResponseEntity.notFound().build();
        }
    }
}
// Admin controller for catalog management, allowing creation, retrieval, searching by name, and deletion of catalogs with logging for tracking actions.
