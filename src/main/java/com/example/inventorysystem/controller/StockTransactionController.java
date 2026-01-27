package com.example.inventorysystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.inventorysystem.enums.Role;
import com.example.inventorysystem.exception.AccessDeniedException;
import com.example.inventorysystem.exception.UserNotFoundException;
import com.example.inventorysystem.model.StockTransaction;
import com.example.inventorysystem.model.User;
import com.example.inventorysystem.repository.UserRepo;
import com.example.inventorysystem.service.StockTransactionService;

@RestController
@RequestMapping("/transactions")
public class StockTransactionController {

    @Autowired
    private StockTransactionService stockTransactionService;

    @Autowired
    private UserRepo userRepo;

    // MANAGER only — view all transactions
    @GetMapping
    public List<StockTransaction> getAllTransactions(
            @RequestParam Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        if (user.getRole() != Role.MANAGER) {
            throw new AccessDeniedException(
                "Only MANAGER can view stock transactions");
        }

        return stockTransactionService.getAllTransactions();
    }

    // MANAGER only — view transactions by product
    @GetMapping("/product/{productId}")
    public List<StockTransaction> getTransactionsByProduct(
            @PathVariable Long productId,
            @RequestParam Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        if (user.getRole() != Role.MANAGER) {
            throw new AccessDeniedException(
                "Only MANAGER can view stock transactions");
        }

        return stockTransactionService.getTransactionsByProduct(productId);
    }
}
