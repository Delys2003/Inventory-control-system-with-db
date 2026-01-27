package com.example.inventorysystem.service;

import java.util.List;

import com.example.inventorysystem.model.StockTransaction;

public interface StockTransactionService {

    List<StockTransaction> getAllTransactions();

    List<StockTransaction> getTransactionsByProduct(Long productId);
}
