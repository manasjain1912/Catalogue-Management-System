package com.example.catalog_management_system.services.admin.catalog;

import com.example.catalog_management_system.dto.CatalogDto;
import com.example.catalog_management_system.entity.Catalog;

import java.util.List;

public interface CatalogService {

     boolean deleteCatalog(Long id);


    Catalog createcatalog(CatalogDto catalogDto);
    List<Catalog> getAllCatalogs();

    List<CatalogDto> getAllCatalogByName(String name);
}
