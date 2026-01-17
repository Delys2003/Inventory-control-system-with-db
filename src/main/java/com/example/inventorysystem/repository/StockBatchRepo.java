package com.example.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventorysystem.model.StockBatch;

@Repository
public interface StockBatchRepo extends JpaRepository<Long, StockBatch>{

}
