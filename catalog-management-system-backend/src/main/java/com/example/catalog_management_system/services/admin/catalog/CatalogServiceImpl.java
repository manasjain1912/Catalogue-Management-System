package com.example.catalog_management_system.services.admin.catalog;
import com.example.catalog_management_system.dto.CatalogDto;
import com.example.catalog_management_system.entity.Catalog;
import com.example.catalog_management_system.exception.CatalogAlreadyExistsException;
import com.example.catalog_management_system.exception.CatalogNotFoundException;
import com.example.catalog_management_system.repository.CatalogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CatalogServiceImpl implements CatalogService {
    private final CatalogRepository catalogRepository;
    private static final Logger logger = LoggerFactory.getLogger(CatalogServiceImpl.class);

    public CatalogServiceImpl(CatalogRepository catalogRepository) {
        this.catalogRepository = catalogRepository;
    }
    @Transactional
    public Catalog createcatalog(CatalogDto catalogDto) {
        logger.info("Creating new catalog: {}", catalogDto.getName());
        try {
            Optional<Catalog> existingCatalog = catalogRepository.findByNameAndIsDeletedFalse(catalogDto.getName());

            if (existingCatalog.isPresent()) {
                logger.error("Catalog with the same name already exists: {}", catalogDto.getName());
                throw new CatalogAlreadyExistsException("Catalog with the same name already exists: " + catalogDto.getName());
            }

            Catalog catalog = new Catalog();
            catalog.setId(catalogDto.getId());
            catalog.setName(catalogDto.getName());
            catalog.setActiveDate(catalogDto.getActiveDate());
            catalog.setIsDeleted(false);
            catalog.setTotalItems(0);
            Catalog savedCatalog = catalogRepository.save(catalog);
            logger.info("Catalog created successfully with ID: {}", savedCatalog.getId());
            return savedCatalog;
        } catch (CatalogAlreadyExistsException e) {
            logger.error("Error creating catalog: {}", e.getMessage());
            throw e;
        }
    }
    @Transactional(readOnly = true)
    public List<Catalog> getAllCatalogs(){
        logger.info("Fetching all active catalogs.");
        return catalogRepository.findAllByIsDeletedFalse();
    }
    @Transactional(readOnly = true)
    public List<CatalogDto> getAllCatalogByName(String name){
        logger.info("Fetching catalogs with name containing: {}", name);
        List<Catalog> catalogs = catalogRepository.findAllByNameContainingAndIsDeletedFalse(name);
        return catalogs.stream().map(Catalog::getDto).collect(Collectors.toList());// Convert Catalogs list to DTOs list
    }
    @Transactional
    public boolean deleteCatalog(Long id) {
        logger.info("Attempting to delete catalog with ID: {}", id);
        try {
            Optional<Catalog> optionalCatalog = catalogRepository.findById(id);
            if (optionalCatalog.isPresent()) {
                Catalog catalog = optionalCatalog.get();
                catalog.setIsDeleted(true); // Mark as soft deleted
                catalogRepository.save(catalog); // Save the updated catalog
                logger.info("Catalog soft-deleted successfully with ID: {}", id);
                return true;
            } else {
                logger.warn("Catalog with ID: {} not found.", id);
                throw new CatalogNotFoundException("Catalog not found with ID: " + id);
            }
        } catch (CatalogNotFoundException e) {
            logger.error("Error deleting catalog: {}", e.getMessage());
            throw e; // Re-throw the exception to be handled by the caller if needed
        }
    }
    @Transactional(readOnly = true)
    public List<Catalog> getAllDeletedCatalogs() {
        // Fetch all soft-deleted catalogs
        logger.info("Fetching all soft-deleted catalogs.");
        return catalogRepository.findAllByIsDeletedTrue();
    }

    @Transactional(readOnly = true)
    public List<CatalogDto> getDeletedCatalogByName(String name) {
        // Fetch soft-deleted catalogs by name
        logger.info("Fetching soft-deleted catalogs with name containing: {}", name);
        List<Catalog> catalogs = catalogRepository.findAllByNameContainingAndIsDeletedTrue(name);
        return catalogs.stream().map(Catalog::getDto).collect(Collectors.toList());
    }
}
// It uses the Catalog repository for data access and incorporates transaction management.
// Key functionalities include creating a new catalog, fetching all active catalogs, searching for catalogs by name, soft-deleting catalogs, and listing deleted catalogs.
