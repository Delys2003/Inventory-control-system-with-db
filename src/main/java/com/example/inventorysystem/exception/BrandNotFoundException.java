package com.example.inventorysystem.exception;

public class BrandNotFoundException extends RuntimeException{

	public BrandNotFoundException(Long id)
	{
		super("Brand Does Not Exist For: "+ id);
		
	}
}
