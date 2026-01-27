package com.example.inventorysystem.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.inventorysystem.enums.Status;
import com.example.inventorysystem.model.StockBatch;

public interface StockBatchRepo extends JpaRepository<StockBatch, Long> {

    // 🔹 Find batches that should be expired
    @Query("""
        SELECT b FROM StockBatch b
        WHERE b.expiryDate < :today
        AND b.status = com.example.inventorysystem.enums.Status.ACTIVE
    """)
    List<StockBatch> findBatchesToExpire(LocalDate today);

    // 🔹 Get already expired batches
    @Query("""
        SELECT b FROM StockBatch b
        WHERE b.status = com.example.inventorysystem.enums.Status.EXPIRED
    """)
    List<StockBatch> findExpiredStock();

    // 🔹 Find any ACTIVE batch for product (for remove stock)
    @Query("""
        SELECT b FROM StockBatch b
        WHERE b.product.productId = :productId
        AND b.status = com.example.inventorysystem.enums.Status.ACTIVE
    """)
    Optional<StockBatch> findAnyActiveBatch(Long productId);

    // 🔹 Sum of active stock
    @Query("""
        SELECT COALESCE(SUM(b.quantity),0)
        FROM StockBatch b
        WHERE b.product.productId = :productId
        AND b.status = com.example.inventorysystem.enums.Status.ACTIVE
    """)
    double sumActiveStock(Long productId);
}
