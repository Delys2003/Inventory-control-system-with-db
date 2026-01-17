package com.example.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.inventorysystem.model.PerishableProduct;
import org.springframework.stereotype.Repository;

@Repository
public interface PerishableProductRepo extends JpaRepository<Long, PerishableProduct> {

}
