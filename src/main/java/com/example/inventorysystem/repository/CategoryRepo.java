package com.example.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;
import com.example.inventorysystem.model.Category;

@Repository
public interface CategoryRepo extends JpaRepository<Long, Category> {

}
