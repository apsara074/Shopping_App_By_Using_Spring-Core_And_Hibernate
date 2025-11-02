package com.shopping.entity;

import java.time.LocalDate;
import javax.persistence.*;
@Entity
@Table(name="Order_Details")
public class OrderDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
  private int orderid;
	@Column(nullable=false)
  private int customerid;
	@Column(nullable=false)
  private int productid;
	@Column(nullable=false)
  private int quantity;
	@Column(nullable=false)
  private LocalDate orderdate;
	@Column(nullable=false)
  private String address;
public OrderDetails() {
	
}
public OrderDetails(int orderid, int customerid, int productid, int quantity, LocalDate orderdate, String address) {
	super();
	this.orderid = orderid;
	this.customerid = customerid;
	this.productid = productid;
	this.quantity = quantity;
	this.orderdate = orderdate;
	this.address = address;
}
public int getOrderid() {
	return orderid;
}
public void setOrderid(int orderid) {
	this.orderid = orderid;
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
public LocalDate getOrderdate() {
	return orderdate;
}
public void setOrderdate(LocalDate orderdate) {
	this.orderdate = orderdate;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
@Override
public String toString() {
	return "OrderDetails [orderid=" + orderid + ", customerid=" + customerid + ", productid=" + productid
			+ ", quantity=" + quantity + ", orderdate=" + orderdate + ", address=" + address + "]";
}
  
}
