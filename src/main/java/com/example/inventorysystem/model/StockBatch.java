package com.example.inventorysystem.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

import com.example.inventorysystem.enums.Status;


@Entity
public class StockBatch {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private LocalDate manufactureDate;
	
	@Column(nullable = true)
	private LocalDate expiryDate;
	
	@Column(nullable = false)
	private double quantity;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Status status;
	
	@JoinColumn(nullable = false , name = "product_id")
	@ManyToOne(optional= false)
	private Product product;

	public StockBatch(Long id, LocalDate manufactureDate, LocalDate expiryDate, double quantity, Status status,
			Product product) {
		super();
		this.id = id;
		this.manufactureDate = manufactureDate;
		this.expiryDate = expiryDate;
		this.quantity = quantity;
		this.status = status;
		this.product = product;
	}
	
	public StockBatch() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getManufactureDate() {
		return manufactureDate;
	}

	public void setManufactureDate(LocalDate manufactureDate) {
		this.manufactureDate = manufactureDate;
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

	public double getQuantity() {
		return quantity;
	}

	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}
	
	
	
}
