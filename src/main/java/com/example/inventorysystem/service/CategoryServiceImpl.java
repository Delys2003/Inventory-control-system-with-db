package com.example.inventorysystem.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventorysystem.repository.CategoryRepo;
import com.example.inventorysystem.model.Category;



@Service
public class CategoryServiceImpl implements CategoryService{
	
	@Autowired
	private CategoryRepo categoryRepo;
	
 
	public Category saveCategory(Category category) 
	{
		 return categoryRepo.save(category);
	}
	
	
	public Category getCategory(Long id) 
	{
		Optional<Category> opt = categoryRepo.findById(id);
		
		if(opt.isPresent())
		{
			return opt.get();
		}
		else 
		{
			return null;
		} 			
	}
	

	public List<Category> listCategory()
	{
		return categoryRepo.findAll();
	}

    public void deleteCategory(Long id) {
    	categoryRepo.deleteById(id);
    }
}
