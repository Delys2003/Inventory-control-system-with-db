package com.example.inventorysystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.inventorysystem.enums.Role;
import com.example.inventorysystem.exception.AccessDeniedException;
import com.example.inventorysystem.exception.UserNotFoundException;
import com.example.inventorysystem.model.Product;
import com.example.inventorysystem.model.User;
import com.example.inventorysystem.repository.UserRepo;
import com.example.inventorysystem.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private UserRepo userRepo;

    // MANAGER only
    @PostMapping
    public Product createProduct(@RequestBody Product product,
                                 @RequestParam Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        if (user.getRole() != Role.MANAGER) {
        	throw new AccessDeniedException("Only MANAGER can perform this operation");
        }

        return productService.saveProduct(product);
    }

    // MANAGER + STAFF
    @GetMapping
    public List<Product> getAllProducts(@RequestParam Long userId) {

        userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return productService.listProducts();
    }

    // MANAGER + STAFF
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id,
                                  @RequestParam Long userId) {

        userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return productService.getProduct(id);
    }

    // MANAGER only
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product,
                                 @RequestParam Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        if (user.getRole() != Role.MANAGER) {
        	throw new AccessDeniedException("Only MANAGER can perform this operation");
        }

        return productService.updateProduct(id, product);
    }

    // MANAGER only
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id,
                              @RequestParam Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        if (user.getRole() != Role.MANAGER) {
        	throw new AccessDeniedException("Only MANAGER can perform this operation");
        }

        productService.deleteProduct(id);
    }
}
