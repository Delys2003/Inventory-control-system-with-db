package com.example.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventorysystem.model.User;

@Repository
public interface UserRepo extends JpaRepository<Long, User>{

}
