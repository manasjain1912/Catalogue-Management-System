package com.example.catalog_management_system.services.user;

import com.example.catalog_management_system.dto.ProductDto;

import java.util.List;

public interface UserProductService {
    List<ProductDto> searchProductByTitle(String title);
    List<ProductDto> getAllProducts();

}
