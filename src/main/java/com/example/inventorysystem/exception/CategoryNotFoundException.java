package com.example.inventorysystem.exception;

public class CategoryNotFoundException extends RuntimeException {

	public  CategoryNotFoundException(Long id) 
	{
		super("Category Does Not Exist For: "+ id);
		
	}
}
