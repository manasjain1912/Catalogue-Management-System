package com.example.catalog_management_system.services.user;

import com.example.catalog_management_system.dto.ProductDto;
import com.example.catalog_management_system.entity.Product;
import com.example.catalog_management_system.exception.ProductNotFoundException;
import com.example.catalog_management_system.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class UserProductServiceImpl implements UserProductService {

    private static final Logger logger = LoggerFactory.getLogger(UserProductServiceImpl.class);

    private final ProductRepository productRepository;

    public UserProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductDto> getAllProducts() {
        logger.info("Fetching all active products.");
        List<Product> products = productRepository.findAllByIsDeletedFalse();
        if (products.isEmpty()) {
            logger.warn("No active products found in the database.");
            throw new ProductNotFoundException("No products available.");
        }

        logger.info("Successfully fetched {} active products.", products.size());
        return products.stream().map(Product::getDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ProductDto> searchProductByTitle(String name) {
        logger.info("Searching active products by name containing: {}", name);
        List<Product> products = productRepository.findAllByNameContainingAndIsDeletedFalse(name);
        if (products.isEmpty()) {
            logger.warn("No active products found with name containing: {}", name);
            throw new ProductNotFoundException("No products found with name: " + name);
        }

        logger.info("Found {} active products with name containing: {}", products.size(), name);
        return products.stream().map(Product::getDto).collect(Collectors.toList());
    }
}
// It fetches active products and allows searching products by name.
// If no products are found, it throws ProductNotFoundException.
