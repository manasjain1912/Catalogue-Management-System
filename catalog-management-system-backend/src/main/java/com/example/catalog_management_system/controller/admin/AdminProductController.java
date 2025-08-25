package com.example.catalog_management_system.controller.admin;

import com.example.catalog_management_system.dto.ProductDto;
import com.example.catalog_management_system.enums.Category;
import com.example.catalog_management_system.repository.ProductRepository;
import com.example.catalog_management_system.services.admin.adminproduct.AdminProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminProductController {

    private final AdminProductService adminProductService;
    private final Logger logger = LoggerFactory.getLogger(AdminProductController.class); // Initialize logger

    public AdminProductController(AdminProductService adminProductService, ProductRepository productRepository) {
        this.adminProductService = adminProductService;
    }

    @PostMapping("/product")
    public ResponseEntity<ProductDto> addProduct(@ModelAttribute  ProductDto productDto) throws IOException {
        logger.info("Adding new product with name: {}", productDto.getName());
        ProductDto productDto1 = adminProductService.addProduct(productDto);
        logger.debug("Product added successfully with ID: {}", productDto1.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(productDto1);
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        logger.info("Fetching all products");
        List<ProductDto> productDtos = adminProductService.getAllProducts();
        logger.debug("Retrieved {} products", productDtos.size());
        return ResponseEntity.ok(productDtos);
    }
    @GetMapping("/catalog/{catalogId}/products")
    public ResponseEntity<List<ProductDto>> getProductsByCatalogId(@PathVariable Long catalogId) {
        logger.info("Fetching products for catalog ID: {}", catalogId);
        List<ProductDto> products = adminProductService.getAllProductsByCatalogId(catalogId);
        logger.debug("Retrieved {} products for catalog ID: {}", products.size(), catalogId);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<List<ProductDto>> getAllProductByName(@PathVariable String name) {
        logger.info("Searching products with name: {}", name);

        List<ProductDto> productDtos = adminProductService.getAllProductByName(name);
        logger.debug("Retrieved {} products with name: {}", productDtos.size(), name);

        return ResponseEntity.ok(productDtos);
    }
    @PutMapping("/{productId}")
    public ResponseEntity<ProductDto> editProduct(@PathVariable Long productId, @RequestBody ProductDto productDto) {
        try {
            ProductDto updatedProduct = adminProductService.editProduct(productId, productDto);
            return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
        } catch (Exception e) {
            // Log the exception and return an appropriate error response
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        logger.info("Deleting product with ID: {}", productId);

        boolean deleted = adminProductService.deleteProduct(productId);
        if (deleted) {
            logger.debug("Product with ID: {} deleted successfully", productId);

            return ResponseEntity.noContent().build();
        }
        logger.warn("Product with ID: {} not found for deletion", productId);

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/categories")
    public ResponseEntity<Category[]> getCategories() {
        logger.info("Fetching all categories");

        return ResponseEntity.ok(Category.values());
    }
}
// Admin controller for product management, enabling adding, retrieving, searching, editing, and deleting products, with logging to monitor actions.
