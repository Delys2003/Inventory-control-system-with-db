package com.example.inventorysystem.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;


@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "product_kind")
public class Product {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long productId;
	
    @Column(nullable = false)
	private String name;
	
	@Column(nullable = false, unique = true)
	private String barcode;
	
	@NotNull
	@Column(nullable = false)
	private String unit;
	
	@NotNull
	@Column(nullable = false)
	private int reorderLevel;
	
	@ManyToOne(optional = false)
	@JoinColumn(name ="category_id")
	private Category category;
	
	@ManyToOne(optional = false)
	@JoinColumn(name ="supplier_id")
	private Supplier supplier;
	
	@ManyToOne(optional = false)
	@JoinColumn(name ="brand_id")
	private Brand brand;
	
	@Transient
	private double currentQuantity;

	public double getCurrentQuantity() {
	    return currentQuantity;
	}

	public void setCurrentQuantity(double currentQuantity) {
	    this.currentQuantity = currentQuantity;
	}
	
	
	public Product () {
		
	}




	public Product(Long productId, String name, String barcode, @NotNull String unit, @NotNull int reorderLevel,
			Category category, Supplier supplier, Brand brand) {
		super();
		this.productId = productId;
		this.name = name;
		this.barcode = barcode;
		this.unit = unit;
		this.reorderLevel = reorderLevel;
		this.category = category;
		this.supplier = supplier;
		this.brand = brand;
	}




	public Long getProductId() {
		return productId;
	}


	public void setProductId(Long productId) {
		this.productId = productId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getBarcode() {
		return barcode;
	}


	public void setBarcode(String barcode) {
		this.barcode = barcode;
	}


	public String getUnit() {
		return unit;
	}


	public void setUnit(String unit) {
		this.unit = unit;
	}


	public int getReorderLevel() {
		return reorderLevel;
	}


	public void setReorderLevel(int reorderLevel) {
		this.reorderLevel = reorderLevel;
	}
	
	public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

	
}
