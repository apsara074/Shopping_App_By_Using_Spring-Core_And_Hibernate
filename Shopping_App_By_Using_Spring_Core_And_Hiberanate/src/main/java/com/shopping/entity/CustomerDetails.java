package com.shopping.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
public class CustomerDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
  private int customerid;
	@Column(nullable = false,name="Customer_Name")
  private String name;
	@Column(unique =true,nullable=false,name="Customer_Emailid" )
  private String emailid;
	@Column(unique =true,nullable=false,name="Customer_Mobile_Number" )
  private long mobileno;
	@Column(nullable = false,name="Customer_Address")
  private String address;
	@Column(nullable = false,name="Customer_Gender")
  private String gender;
	@Column(unique =true,nullable=false,name="Password" )
  private String password;
public CustomerDetails() {
	
}
public CustomerDetails(int customerid, String name, String emailid, long mobileno, String address, String gender,
		String password) {
	super();
	this.customerid = customerid;
	this.name = name;
	this.emailid = emailid;
	this.mobileno = mobileno;
	this.address = address;
	this.gender = gender;
	this.password = password;
}
public int getCustomerid() {
	return customerid;
}
public void setCustomerid(int customerid) {
	this.customerid = customerid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmailid() {
	return emailid;
}
public void setEmailid(String emailid) {
	this.emailid = emailid;
}
public long getMobileno() {
	return mobileno;
}
public void setMobileno(long mobileno) {
	this.mobileno = mobileno;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
@Override
public String toString() {
	return "CustomerDetails [customerid=" + customerid + ", name=" + name + ", emailid=" + emailid + ", mobileno="
			+ mobileno + ", address=" + address + ", gender=" + gender + ", password=" + password + "]";
}

  
}
