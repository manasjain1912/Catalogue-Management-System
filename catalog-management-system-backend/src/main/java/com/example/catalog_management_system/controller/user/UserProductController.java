package com.example.catalog_management_system.controller.user;

import com.example.catalog_management_system.dto.ProductDto;
import com.example.catalog_management_system.services.user.UserProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserProductController {
    private final UserProductService userProductService;
    private static final Logger logger = LoggerFactory.getLogger(UserProductController.class);

    public UserProductController(UserProductService userProductService) {
        this.userProductService = userProductService;


    }
    @GetMapping("/products")
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        logger.info("Fetching all products");
        List<ProductDto> productDtos = userProductService.getAllProducts();
        logger.debug("Fetched {} products", productDtos.size());
        return ResponseEntity.ok(productDtos);
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<List<ProductDto>> getAllProductByName(@PathVariable String name) {
        logger.info("Searching for products with name: {}", name);
        List<ProductDto> productDtos = userProductService.searchProductByTitle(name);
        logger.debug("Found {} products with name: {}", productDtos.size(), name);
        return ResponseEntity.ok(productDtos);
    }

}
// User controller for viewing products, allowing users to retrieve all products or search by name, with logging for tracking.
