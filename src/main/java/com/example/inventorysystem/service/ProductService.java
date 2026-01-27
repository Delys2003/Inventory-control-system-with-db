package com.example.inventorysystem.service;

import java.util.List;
import com.example.inventorysystem.model.Product;

public interface ProductService {

    Product saveProduct(Product product);

    Product getProduct(Long id);

    List<Product> listProducts();

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);
}
