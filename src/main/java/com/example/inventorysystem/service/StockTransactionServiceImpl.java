package com.example.inventorysystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventorysystem.model.StockTransaction;
import com.example.inventorysystem.repository.StockTransactionRepo;

@Service
public class StockTransactionServiceImpl implements StockTransactionService {

    @Autowired
    private StockTransactionRepo stockTransactionRepo;

    public List<StockTransaction> getAllTransactions() {
        return stockTransactionRepo.findAll();
    }

    public List<StockTransaction> getTransactionsByProduct(Long productId) {
        return stockTransactionRepo.findByProduct_ProductId(productId);
    }
}
