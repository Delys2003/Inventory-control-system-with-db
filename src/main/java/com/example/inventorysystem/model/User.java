package com.example.inventorysystem.model;


import com.example.inventorysystem.enums.Role;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class User {

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false , unique = true , length = 50)
	@NotBlank
	@Size( min = 5 , max = 50)
	private String username;
	
	@Column(unique= true,nullable = false)
	private String password;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Role role;
	
	public User() {
		
	}
	
	public User(Long id,String username,String password,Role role ) {
		super();
		this.id=id;
		this.username= username;
		this.password=password;
		this.role=role;
	}
	
	public void setId(Long id) {
		this.id=id;
	}
	
	public Long getId() {
		return this.id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}
	
	
}
