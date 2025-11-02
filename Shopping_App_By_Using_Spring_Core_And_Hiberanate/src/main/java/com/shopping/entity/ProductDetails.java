package com.shopping.entity;

import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.*;
@Entity
public class ProductDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;
	@Column(nullable=false)
  private String name;
	@Column(nullable=false)
  private double price;
	@Column(nullable=false)
  private String brand;
	@Column(nullable=false)
  private int discount;
	@Column(nullable=false)
  private String category;
	@Column(nullable=false)
  private int quantity;
	@Column(nullable=false)
  private LocalDate mfdate;
	@Column(nullable=false)
  private LocalDate exdate;
public ProductDetails() {
	
}
public ProductDetails(int id, String name, double price, String brand, int discount, String category, int quantity,
		LocalDate mfdate, LocalDate exdate) {
	super();
	this.id = id;
	this.name = name;
	this.price = price;
	this.brand = brand;
	this.discount = discount;
	this.category = category;
	this.quantity = quantity;
	this.mfdate = mfdate;
	this.exdate = exdate;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public String getBrand() {
	return brand;
}
public void setBrand(String brand) {
	this.brand = brand;
}
public int getDiscount() {
	return discount;
}
public void setDiscount(int discount) {
	this.discount = discount;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public LocalDate getMfdate() {
	return mfdate;
}
public void setMfdate(LocalDate mfdate) {
	this.mfdate = mfdate;
}
public LocalDate getExdate() {
	return exdate;
}
public void setExdate(LocalDate exdate) {
	this.exdate = exdate;
}
@Override
public String toString() {
	return "ProductDetails [id=" + id + ", name=" + name + ", price=" + price + ", brand=" + brand + ", discount="
			+ discount + ", category=" + category + ", quantity=" + quantity + ", mfdate=" + mfdate + ", exdate="
			+ exdate + "]";
}
  
  
  
}
