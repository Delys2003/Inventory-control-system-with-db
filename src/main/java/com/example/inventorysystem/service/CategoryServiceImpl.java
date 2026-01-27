package com.example.inventorysystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventorysystem.exception.CategoryNotFoundException;
import com.example.inventorysystem.model.Category;
import com.example.inventorysystem.repository.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public Category saveCategory(Category category) {
        return categoryRepo.save(category);
    }

    @Override
    public Category getCategory(Long id) {
        return categoryRepo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    @Override
    public List<Category> listCategory() {
        return categoryRepo.findAll();
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = getCategory(id);
        categoryRepo.delete(category);
    }

    @Override
    public Category updateCategory(Long id, Category category) {

        Category existing = categoryRepo.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        if (category.getCategoryName() != null) {
            existing.setCategoryName(category.getCategoryName());
        }

        return categoryRepo.save(existing);
    }
}
