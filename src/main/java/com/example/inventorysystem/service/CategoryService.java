package com.example.inventorysystem.service;

import java.util.List;

import com.example.inventorysystem.model.Category;

public interface CategoryService {
	
	public Category saveCategory(Category category);
	public Category getCategory(Long id);
	public List<Category> listCategory();
	public void deleteCategory(Long id);
	public Category updateCategory(Long id, Category category);

}
