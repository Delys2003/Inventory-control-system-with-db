package com.example.inventorysystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventorysystem.model.Product;
import com.example.inventorysystem.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    public Product saveProduct(Product product) {
        return productRepo.save(product);
    }

    public Product getProduct(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> listProducts() {
        return productRepo.findAll();
    }

    public Product updateProduct(Long id, Product product) {

        Product existing = getProduct(id);

        if (product.getName() != null) {
            existing.setName(product.getName());
        }
        if (product.getBarcode() != null) {
            existing.setBarcode(product.getBarcode());
        }
        if (product.getUnit() != null) {
            existing.setUnit(product.getUnit());
        }
        if (product.getReorderLevel() > 0) {
            existing.setReorderLevel(product.getReorderLevel());
        }
        if (product.getCategory() != null) {
            existing.setCategory(product.getCategory());
        }
        if (product.getBrand() != null) {
            existing.setBrand(product.getBrand());
        }
        if (product.getSupplier() != null) {
            existing.setSupplier(product.getSupplier());
        }

        return productRepo.save(existing);
    }

    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }
}
