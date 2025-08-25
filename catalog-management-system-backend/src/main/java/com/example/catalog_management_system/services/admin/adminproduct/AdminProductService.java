package com.example.catalog_management_system.services.admin.adminproduct;

import com.example.catalog_management_system.dto.ProductDto;

import java.util.List;

public interface AdminProductService {
    ProductDto addProduct(ProductDto productDto);

    List<ProductDto> getAllProducts();
    List<ProductDto> getAllProductByName(String name);
    List<ProductDto> getAllProductsByCatalogId(Long catalogId);
    boolean deleteProduct(Long id);
    ProductDto editProduct(Long productId, ProductDto productDto);
}
