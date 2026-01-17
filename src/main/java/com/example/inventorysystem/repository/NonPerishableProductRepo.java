package com.example.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.inventorysystem.model.NonPerishableProduct;
import org.springframework.stereotype.Repository;

@Repository
public interface NonPerishableProductRepo extends JpaRepository<Long, NonPerishableProduct> {

}
