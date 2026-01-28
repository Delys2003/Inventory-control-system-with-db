package com.example.inventorysystem.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventorysystem.enums.Status;
import com.example.inventorysystem.enums.TransactionType;
import com.example.inventorysystem.exception.*;
import com.example.inventorysystem.model.*;
import com.example.inventorysystem.repository.*;

@Service
public class StockBatchServiceImpl implements StockBatchService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private StockBatchRepo stockBatchRepo;

    @Autowired
    private StockTransactionRepo transactionRepo;

    // ---------------- ADD STOCK ----------------
    @Override
    public StockBatch addStock(Long productId,
                               double quantity,
                               LocalDate expiryDate,
                               Long userId) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        StockBatch batch = new StockBatch();
        batch.setProduct(product);
        batch.setQuantity(quantity);
        batch.setReceivedDate(LocalDate.now());
        batch.setExpiryDate(expiryDate);
        batch.setStatus(Status.ACTIVE);

        StockBatch savedBatch = stockBatchRepo.save(batch);

        transactionRepo.save(
                new StockTransaction(
                        TransactionType.IN,
                        (int) quantity,
                        product,
                        user
                )
        );

        return savedBatch;
    }

    // ---------------- REMOVE STOCK ----------------
    @Override
    public void removeStock(Long productId,
                            double quantity,
                            Long userId) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        StockBatch batch = stockBatchRepo
                .findAnyActiveBatch(productId)
                .orElseThrow(() -> new StockNotFoundException(productId));

        if (batch.getQuantity() < quantity) {
            throw new InsufficientStockException(
                    productId,
                    quantity,
                    batch.getQuantity()
            );
        }

        batch.setQuantity(batch.getQuantity() - quantity);

        if (batch.getQuantity() == 0) {
            batch.setStatus(Status.EXPIRED);
        }

        stockBatchRepo.save(batch);

        transactionRepo.save(
                new StockTransaction(
                        TransactionType.OUT,
                        (int) quantity,
                        product,
                        user
                )
        );
    }

    // ---------------- EXPIRE STOCK ----------------
    private void markExpiredStock() {

        List<StockBatch> batches =
                stockBatchRepo.findBatchesToExpire(LocalDate.now());

        for (StockBatch batch : batches) {

            batch.setStatus(Status.EXPIRED);
            stockBatchRepo.save(batch);

            transactionRepo.save(
                    new StockTransaction(
                            TransactionType.EXPIRED,
                            (int) batch.getQuantity(),
                            batch.getProduct(),
                            null
                    )
            );
        }
    }

    // ---------------- VIEW EXPIRED STOCK ----------------
    @Override
    public List<StockBatch> getExpiredStock() {
        markExpiredStock();
        return stockBatchRepo.findExpiredStock();
    }

    // ---------------- REORDER ALERT ----------------
    @Override
    public List<Product> getReorderAlertProducts() {

        List<Product> products = productRepo.findAll();
        List<Product> alertList = new ArrayList<>();

        for (Product product : products) {

            double totalStock =
                    stockBatchRepo.sumActiveStock(product.getProductId());

            // 👇 attach current available quantity
            product.setCurrentQuantity(totalStock);

            if (totalStock <= product.getReorderLevel()) {
                alertList.add(product);
            }
        }
        return alertList;
    }
}
