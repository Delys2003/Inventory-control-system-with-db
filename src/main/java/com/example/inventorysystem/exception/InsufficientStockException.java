package com.example.inventorysystem.exception;

public class InsufficientStockException extends RuntimeException {

    private final Long productId;
    private final double requestedQuantity;
    private final double availableQuantity;

    public InsufficientStockException(Long productId,
                                      double requestedQuantity,
                                      double availableQuantity) {
        super("Insufficient stock for product id: " + productId +
              " | Requested: " + requestedQuantity +
              " | Available: " + availableQuantity);
        this.productId = productId;
        this.requestedQuantity = requestedQuantity;
        this.availableQuantity = availableQuantity;
    }

    public Long getProductId() {
        return productId;
    }

    public double getRequestedQuantity() {
        return requestedQuantity;
    }

    public double getAvailableQuantity() {
        return availableQuantity;
    }
}
