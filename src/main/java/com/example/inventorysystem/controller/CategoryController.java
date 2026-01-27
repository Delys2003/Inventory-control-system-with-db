package com.example.inventorysystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventorysystem.model.Category;
import com.example.inventorysystem.service.CategoryService;

@RestController
public class CategoryController {

@Autowired	
CategoryService categoryService;

@PostMapping("/categorysave")
public Category  saveCategory( @RequestBody Category category) {
	 return categoryService.saveCategory(category);
}

@GetMapping("/categorygetAll")
public List<Category> listCategory()
{
	return categoryService.listCategory();
}

@GetMapping("/categorygetById/{id}")
public Category getCategory(@PathVariable  Long id)
{
	return categoryService.getCategory(id);
}

@DeleteMapping("/categorydelete/{id}")
public void deleteCategory(@PathVariable Long id) {
	categoryService.deleteCategory(id);
}


@PatchMapping("/categoryupdate/{id}")
public Category updateCategory(@PathVariable Long id, @RequestBody Category category ) {
	return categoryService.updateCategory(id,category);

}

}
