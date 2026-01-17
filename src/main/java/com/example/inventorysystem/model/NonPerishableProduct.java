package com.example.inventorysystem.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "non_perishable_product")
public class NonPerishableProduct extends Product {
    // No expiry logic
}
