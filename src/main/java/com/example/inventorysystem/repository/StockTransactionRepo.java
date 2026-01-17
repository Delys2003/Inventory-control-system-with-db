package com.example.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventorysystem.model.StockTransaction;


@Repository
public interface StockTransactionRepo extends JpaRepository<Long, StockTransaction>{

}
