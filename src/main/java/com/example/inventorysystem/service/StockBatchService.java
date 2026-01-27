package com.example.inventorysystem.service;

import java.time.LocalDate;
import java.util.List;

import com.example.inventorysystem.model.Product;
import com.example.inventorysystem.model.StockBatch;

public interface StockBatchService {

    StockBatch addStock(Long productId,
                        double quantity,
                        LocalDate expiryDate,
                        Long userId);

    void removeStock(Long productId,
                     double quantity,
                     Long userId);

    List<StockBatch> getExpiredStock();

    List<Product> getReorderAlertProducts();
}
