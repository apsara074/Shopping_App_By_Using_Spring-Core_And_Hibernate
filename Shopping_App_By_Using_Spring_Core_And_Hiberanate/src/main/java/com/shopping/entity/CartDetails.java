package com.shopping.entity;

import javax.persistence.*;

@Entity
@Table(name = "cartdetails")
public class CartDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
 private int cartid;
 private int customerid;
 private int productid;
 private int quantity;
public CartDetails() {
	
}
public CartDetails(int cartid, int customerid, int productid, int quantity) {
	super();
	this.cartid = cartid;
	this.customerid = customerid;
	this.productid = productid;
	this.quantity = quantity;
}
public int getCartid() {
	return cartid;
}
public void setCartid(int cartid) {
	this.cartid = cartid;
}
public int getCustomerid() {
	return customerid;
}
public void setCustomerid(int customerid) {
	this.customerid = customerid;
}
public int getProductid() {
	return productid;
}
public void setProductid(int productid) {
	this.productid = productid;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
@Override
public String toString() {
	return "CartDetails [cartid=" + cartid + ", customerid=" + customerid + ", productid=" + productid + ", quantity="
			+ quantity + "]";
}
 
}
