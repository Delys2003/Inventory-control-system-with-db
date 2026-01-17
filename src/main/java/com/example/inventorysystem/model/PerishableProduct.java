package com.example.inventorysystem.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "perishable_product")
public class PerishableProduct extends Product {
}

