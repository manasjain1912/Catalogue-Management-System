package com.example.catalog_management_system.exception;

public class CatalogAlreadyExistsException extends RuntimeException {
    public CatalogAlreadyExistsException(String message) {
        super(message);
    }
}