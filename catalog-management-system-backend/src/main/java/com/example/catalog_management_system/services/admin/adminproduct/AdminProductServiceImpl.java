package com.example.catalog_management_system.services.admin.adminproduct;
import com.example.catalog_management_system.exception.ProductNotFoundException;
import com.example.catalog_management_system.repository.CatalogRepository;
import com.example.catalog_management_system.dto.ProductDto;
import com.example.catalog_management_system.entity.Catalog;
import com.example.catalog_management_system.enums.Category;
import com.example.catalog_management_system.entity.Product;
import com.example.catalog_management_system.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdminProductServiceImpl implements AdminProductService {
    private static final Logger logger = LoggerFactory.getLogger(AdminProductServiceImpl.class);
    private final ProductRepository productRepository;
    private final CatalogRepository catalogRepository;
    public AdminProductServiceImpl(ProductRepository productRepository, CatalogRepository catalogRepository) {
        this.productRepository = productRepository;
        this.catalogRepository = catalogRepository;
    }
    @Transactional
    public ProductDto addProduct(ProductDto productDto) {
        logger.info("Adding product: {}", productDto.getName());

        Product product = new Product();
        product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        Catalog catalog= catalogRepository.findById(productDto.getCatalogId()).orElseThrow(() -> new ProductNotFoundException("Catalog not found with ID: " + productDto.getCatalogId()));

        product.setCatalog(catalog);
        Category category = Category.valueOf(productDto.getCategory().toUpperCase());
        product.setCategory(category);
        product.setDeleted(false);
        catalog.setTotalItems(catalog.getTotalItems() + 1);
        Product savedProduct = productRepository.save(product);

        logger.debug("Product added successfully with ID: {}", savedProduct.getId());


        return productRepository.save(product).getDto();
    }

    public List<ProductDto> getAllProducts() {
        logger.info("Fetching all products.");

        List<Product> products = productRepository.findAllByIsDeletedFalse();
        if (products.isEmpty()) {
            logger.info("No products found.");
        } else {
            logger.info("Found {} products.", products.size());
        }
        return products.stream().map(Product::getDto).collect(Collectors.toList());
    }

    public List<ProductDto> getAllProductByName(String name) {
        logger.info("Fetching products with name containing: {}", name);

        List<Product> products = productRepository.findAllByNameContainingAndIsDeletedFalse(name);
        if (products.isEmpty()) {
            logger.info("No products found with name containing: {}", name);
        } else {
            logger.info("Found {} products with name containing: {}", products.size(), name);
        }

        return products.stream().map(Product::getDto).collect(Collectors.toList());
    }
    public List<ProductDto> getAllProductsByCatalogId(Long catalogId) {
        logger.info("Fetching products for catalog with ID: {}", catalogId);

        List<Product> products = productRepository.findAllByCatalogIdAndIsDeletedFalse(catalogId);
        if (products.isEmpty()) {
            logger.info("No products found for catalog with ID: {}", catalogId);
        } else {
            logger.info("Found {} products for catalog with ID: {}", products.size(), catalogId);
        }
        return products.stream().map(Product::getDto).collect(Collectors.toList());
    }

    @Transactional
    public boolean deleteProduct(Long id) {
        // Find the product by its ID
        logger.info("Attempting to delete product with ID: {}", id);

        Optional<Product> optionalProduct = productRepository.findById(id);
        Product product1 = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));

        if (optionalProduct.isPresent()) {
            logger.info("Product found with ID: {}", id);

            Product product = optionalProduct.get();
            product.setDeleted(true);
            productRepository.save(product);
            // Get the associated catalog
            Catalog catalog = product.getCatalog();
            // Decrement the totalItems of the catalog
            if (catalog != null) {
                catalog.setTotalItems(catalog.getTotalItems() - 1);
                catalogRepository.save(catalog); // Save the updated catalog
            }
            logger.debug("Product deleted successfully with ID: {}", id);

            return true;
        }
        logger.warn("Product not found with ID: {}", id);

        return false;
    }
    @Transactional
    public ProductDto editProduct(Long productId, ProductDto productDto) {
        logger.info("Attempting to edit product with ID: {}", productId);

        // Find the product by its ID
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + productId));

        // Update product details
        existingProduct.setName(productDto.getName());
        existingProduct.setDescription(productDto.getDescription());
        existingProduct.setPrice(productDto.getPrice());

        // If catalog ID has changed, update catalog and adjust item count in old/new catalogs
        if (!existingProduct.getCatalog().getId().equals(productDto.getCatalogId())) {
            Catalog newCatalog = catalogRepository.findById(productDto.getCatalogId())
                    .orElseThrow(() -> new ProductNotFoundException("Catalog not found with ID: " + productDto.getCatalogId()));

            // Update the catalog details (if catalog has changed)
            Catalog oldCatalog = existingProduct.getCatalog();
            oldCatalog.setTotalItems(oldCatalog.getTotalItems() - 1); // Decrease item count from the old catalog
            catalogRepository.save(oldCatalog);

            existingProduct.setCatalog(newCatalog);
            newCatalog.setTotalItems(newCatalog.getTotalItems() + 1); // Increase item count in the new catalog
            catalogRepository.save(newCatalog);
        }

        // Update product category
        Category category = Category.valueOf(productDto.getCategory().toUpperCase());
        existingProduct.setCategory(category);

        // Save the updated product
        Product updatedProduct = productRepository.save(existingProduct);
        logger.info("Product updated successfully with ID: {}", updatedProduct.getId());

        // Return the updated product as a DTO
        return updatedProduct.getDto();
    }
}
// The service includes methods for adding a product, fetching all products or products by name/catalog, editing product details, and handling soft deletion.
