package com.example.inventorysystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.inventorysystem.model.StockTransaction;

public interface StockTransactionRepo
        extends JpaRepository<StockTransaction, Long> {

    // 👇 ADD THIS METHOD
    List<StockTransaction> findByProduct_ProductId(Long productId);
}
