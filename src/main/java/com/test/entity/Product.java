package com.test.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
   private String name;
   @Column(nullable = false)
   private int quantity;
   private int price;
   private  String description;
   
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public int getQuantity() {
	return quantity;
   }
   public void setQuantity(int quantity) {
	this.quantity = quantity;
   }
   public int getPrice() {
	return price;
   }
   public void setPrice(int price) {
	this.price = price;
   }
   public String getDescription() {
	return description;
   }
   public void setDescription(String description) {
	this.description = description;
   }
   public Long getId() {
	return id;
   }
   public void setId(Long id) {
	this.id = id;
   }
   
}
