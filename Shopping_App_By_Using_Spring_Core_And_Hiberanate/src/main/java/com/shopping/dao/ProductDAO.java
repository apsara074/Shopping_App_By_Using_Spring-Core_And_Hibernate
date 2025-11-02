package com.shopping.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import com.shopping.entity.ProductDetails;
@Component
public class ProductDAO {

	@Autowired
	EntityManager entityManger;
	@Autowired
	EntityTransaction entityTransaction;
	@Autowired
	Scanner sc;
	int sno = 0;
	public void insertCProductDetails(ProductDetails productDetails)
	  {
		entityTransaction.begin();
//		  to begin transaction before start operation
		entityManger.persist(productDetails);
//		  now it give to orm tool it should perform operation
		entityTransaction.commit();
//		  to store permanently
		  System.out.println(productDetails.getName()+" Registration Successfull..."); 
	  }
//	public void selectAllProducts() {
//		 
//		String select="select prod from ProductDetails prod";
//		Query query=entityManger.createQuery(select);
//		List<ProductDetails> productDetails=query.getResultList();
//		if(productDetails.isEmpty()) {
//			System.out.println("No Data Found!");
//		}
//		else {
//			productDetails.forEach((product)->{
//				sno++;
//				System.out.println("S.No: "+sno);
//				System.out.println("Product Name : "+product.getName());
//				System.out.println("Product Price : "+product.getPrice());
//				System.out.println("Product Brand : "+product.getBrand());
//				System.out.println("Product Category : "+product.getCategory());
//				System.out.println("Product Discount : "+product.getDiscount());
//				System.out.println("Product MFdate : "+product.getMfdate());
//				System.out.println("Product EXdate : "+product.getExdate());
//				System.out.println("---------------------------------------------------");
//			});
//		}
//		System.out.println("Enter S.NO To Select the Product To Purchase Or Add To Cart");
//		int selection=sc.nextInt();
//		ProductDetails product=productDetails.get(selection-1);//IN LIST index strat from 0
//		sno++;
//		System.out.println("S.No: "+sno);
//		System.out.println("Product Name : "+product.getName());
//		System.out.println("Product Price : "+product.getPrice());
//		System.out.println("Product Brand : "+product.getBrand());
//		System.out.println("Product Category : "+product.getCategory());
//		System.out.println("Product Discount : "+product.getDiscount());
//		System.out.println("Product MFdate : "+product.getMfdate());
//		System.out.println("Product EXdate : "+product.getExdate());
//		System.out.println("------------------------------------------------------------------");
//		
//		System.out.println("Enter Quantity");
//		int quantity=sc.nextInt();
//		if(quantity <=product.getQuantity()) {
//			System.out.println("Enter \n 1.To Buy \n 2.To Add to Cart");
//			switch(sc.nextInt()) {
//			case 1:
//				System.out.println("Product Name : "+product.getName());
//				System.out.println("Product Price : "+product.getPrice());
//				System.out.println("Product Brand : "+product.getBrand());
//				System.out.println("Product Discount : "+product.getDiscount());
//				double discount=product.getDiscount()*quantity;
//				double totalPrice=product.getPrice()*quantity;
//				System.out.println("Product Total Price : "+totalPrice);
//				double discountAmount=((discount/100)*totalPrice);
//				double totalAmount=totalPrice-discountAmount;
//				System.out.println("Discounted Amount: "+discountAmount);
//				System.out.println("Total Amount Should be paid : "+totalAmount);
//				break;
//			case 2:
//				System.out.println("Added into a cart");
//			default:
//				break;
//			}
//		}
//		else {
//			System.out.println("Quantity Exceeded");
//		}
//		
//	}
	// ProductDAO.java
	public List<ProductDetails> selectAllProducts() {
	    String select = "SELECT p FROM ProductDetails p";
	    Query query = entityManger.createQuery(select, ProductDetails.class);
	    return query.getResultList(); // only fetches, does NOT ask for input
	}

}
