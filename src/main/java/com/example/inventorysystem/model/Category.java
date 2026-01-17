package com.example.inventorysystem.model;
import jakarta.persistence.*;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long categoryId;
	
	private String CategoryName;

	public Category(Long categoryId, String categoryName) {
		super();
		this.categoryId = categoryId;
		CategoryName = categoryName;
	}
	public Category() {
		
	}
	public Long getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}
	public String getCategoryName() {
		return CategoryName;
	}
	public void setCategoryName(String categoryName) {
		CategoryName = categoryName;
	}
	
}
