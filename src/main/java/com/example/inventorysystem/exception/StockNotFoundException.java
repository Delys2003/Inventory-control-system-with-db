package com.example.inventorysystem.exception;

public class StockNotFoundException extends RuntimeException {

    private final Long productId;

    public StockNotFoundException(Long productId) {
        super("No active stock found for product id: " + productId);
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
}
