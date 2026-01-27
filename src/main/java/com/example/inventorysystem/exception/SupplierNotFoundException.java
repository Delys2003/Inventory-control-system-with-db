package com.example.inventorysystem.exception;

public class SupplierNotFoundException extends RuntimeException {

    public SupplierNotFoundException(Long id) {
        super("Supplier not found with id: " + id);
    }
}
