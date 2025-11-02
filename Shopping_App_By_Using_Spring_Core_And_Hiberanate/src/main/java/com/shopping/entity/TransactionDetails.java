package com.shopping.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import javax.persistence.*;
@Entity
public class TransactionDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
  private int transcationid;
	@Column(nullable=false)
  private LocalDate transactiondate;
	@Column(nullable=false)
  private LocalTime transactiontime;
	@Column(nullable=false)
  private int customerid;
	@Column(nullable=false)
  private int productid;
	@Column(nullable=false)
  private double amount;
	@Column(nullable=false)
  private String status;
	@Column(nullable=false)
  private String transactiontype;
public TransactionDetails() {
	
}
public TransactionDetails(int transcationid, LocalDate transactiondate, LocalTime transactiontime, int customerid,
		int productid, double amount, String status, String transactiontype) {
	super();
	this.transcationid = transcationid;
	this.transactiondate = transactiondate;
	this.transactiontime = transactiontime;
	this.customerid = customerid;
	this.productid = productid;
	this.amount = amount;
	this.status = status;
	this.transactiontype = transactiontype;
}
public int getTranscationid() {
	return transcationid;
}
public void setTranscationid(int transcationid) {
	this.transcationid = transcationid;
}
public LocalDate getTransactiondate() {
	return transactiondate;
}
public void setTransactiondate(LocalDate transactiondate) {
	this.transactiondate = transactiondate;
}
public LocalTime getTransactiontime() {
	return transactiontime;
}
public void setTransactiontime(LocalTime transactiontime) {
	this.transactiontime = transactiontime;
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
public double getAmount() {
	return amount;
}
public void setAmount(double amount) {
	this.amount = amount;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public String getTransactiontype() {
	return transactiontype;
}
public void setTransactiontype(String transactiontype) {
	this.transactiontype = transactiontype;
}
@Override
public String toString() {
	return "TransactionDetails [transcationid=" + transcationid + ", transactiondate=" + transactiondate
			+ ", transactiontime=" + transactiontime + ", customerid=" + customerid + ", productid=" + productid
			+ ", amount=" + amount + ", status=" + status + ", transactiontype=" + transactiontype + "]";
}

  
}
