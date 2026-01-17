package com.example.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventorysystem.model.Brand;

@Repository
public interface BrandRepo extends JpaRepository<Long, Brand>{

}
