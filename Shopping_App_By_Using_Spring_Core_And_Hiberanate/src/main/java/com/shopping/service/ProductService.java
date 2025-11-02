package com.shopping.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.shopping.dao.ProductDAO;
import com.shopping.entity.ProductDetails;
@Component
public class ProductService {
	@Autowired 
	Scanner sc;
	@Autowired
	ProductDAO productDao;
	public void addTheProduct() { 
		System.out.println("Enter Product Name");
		String name=sc.next();
		System.out.println("Enter Product Price");
		double price=sc.nextDouble();
		System.out.println("Enter Product Brand");
		String brand=sc.next();
		System.out.println("Enter Product Discount");
		int discount=sc.nextInt();
		System.out.println("Enter Product Category");
		String category=sc.next();
		System.out.println("Enter Product Quantity");
		int quantity=sc.nextInt();
		System.out.println("Enter Product MFdate");
		String mfdate=sc.next();
		System.out.println("Enter Product EXdate");
		String exdate=sc.next();
		ProductDetails productDetails=new ProductDetails();
		productDetails.setName(name); 
		productDetails.setPrice(price);
		productDetails.setBrand(brand);
		productDetails.setDiscount(discount); 
		productDetails.setCategory(category);
		productDetails.setQuantity(quantity);
		LocalDate localMfDate = LocalDate.parse(mfdate);
		productDetails.setMfdate(localMfDate);
		LocalDate localExDate = LocalDate.parse(exdate);
		productDetails.setExdate(localExDate);
		productDao.insertCProductDetails(productDetails);
	}
	public List<ProductDetails> selectProductDetails() {
	    List<ProductDetails> products = productDao.selectAllProducts();
	    System.out.println("***------Product Details------***");
	    int sno = 0;
	    for (ProductDetails p : products) {
	        sno++;
	        System.out.println("S.No: " + sno);
	        System.out.println("Product Name : " + p.getName());
	        System.out.println("Product Price : " + p.getPrice());
	        System.out.println("Product Brand : " + p.getBrand());
	        System.out.println("Product Category : " + p.getCategory());
	        System.out.println("Product Discount : " + p.getDiscount());
	        System.out.println("Product MFdate : " + p.getMfdate());
	        System.out.println("Product EXdate : " + p.getExdate());
	        System.out.println("---------------------------------------------------");
	    }
	    return products; // return list for selection
	}


	// Returns the ProductDetails object based on S.NO
	 public ProductDetails getProductBySNo(int sNo) {
	     List<ProductDetails> products = productDao.selectAllProducts();
	     if (sNo <= 0 || sNo > products.size()) {
	         System.out.println("Invalid product number selected!");
	         return null;
	     }
	     return products.get(sNo - 1); // list index starts from 0
	 }

	}

