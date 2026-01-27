package com.example.inventorysystem.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.inventorysystem.enums.Role;
import com.example.inventorysystem.exception.AccessDeniedException;
import com.example.inventorysystem.exception.UserNotFoundException;
import com.example.inventorysystem.model.Product;
import com.example.inventorysystem.model.StockBatch;
import com.example.inventorysystem.model.User;
import com.example.inventorysystem.repository.UserRepo;
import com.example.inventorysystem.service.StockBatchService;

@RestController
@RequestMapping("/stock")
public class StockBatchController {

    @Autowired
    private StockBatchService stockBatchService;

    @Autowired
    private UserRepo userRepo;

    // STAFF + MANAGER
    @PostMapping("/add")
    public StockBatch addStock(@RequestParam Long productId,
                               @RequestParam double quantity,
                               @RequestParam(required = false) LocalDate expiryDate,
                               @RequestParam Long userId) {

        userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return stockBatchService.addStock(
                productId, quantity, expiryDate, userId);
    }

    // STAFF + MANAGER
    @PostMapping("/remove")
    public void removeStock(@RequestParam Long productId,
                            @RequestParam double quantity,
                            @RequestParam Long userId) {

        userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        stockBatchService.removeStock(productId, quantity, userId);
    }

    // MANAGER only — expired stock
    @GetMapping("/expired")
    public List<StockBatch> getExpiredStock(@RequestParam Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        if (user.getRole() != Role.MANAGER) {
            throw new AccessDeniedException(
                "Only MANAGER can view expired stock");
        }

        return stockBatchService.getExpiredStock();
    }

    // MANAGER only — reorder alerts
    @GetMapping("/reorder-alerts")
    public List<Product> reorderAlerts(@RequestParam Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        if (user.getRole() != Role.MANAGER) {
            throw new AccessDeniedException(
                "Only MANAGER can view reorder alerts");
        }

        return stockBatchService.getReorderAlertProducts();
    }
}
