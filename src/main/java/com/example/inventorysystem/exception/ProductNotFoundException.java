package com.example.inventorysystem.exception;

public class ProductNotFoundException extends RuntimeException{

	public ProductNotFoundException(Long id) {
		super("Product Not Found For id: "+id);
	}
}
