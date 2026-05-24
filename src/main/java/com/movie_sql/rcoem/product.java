package com.movie_sql.rcoem;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
public class product {
	
	@Id
	@NotNull(message = "ID cannot be null")
	private Integer id;
	
	@NotBlank(message = "Name cannot be blank")
	@NotEmpty(message = "Name cannot be empty")
	private String name;
	
	@NotNull(message = "Available quantity cannot be null")
	private Integer available;
	
	@NotNull(message = "Price cannot be null")
	private Double price;
	
	public product() {
		
	}
	
	public product(Integer id, String name, Integer available, Double price) {
		this.id=id;
		this.name=name;
		this.available=available;
		this.price=price;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAvailable() {
		return available;
	}

	public void setAvailable(Integer available) {
		this.available = available;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

}
