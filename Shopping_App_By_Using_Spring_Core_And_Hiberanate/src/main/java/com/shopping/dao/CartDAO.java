package com.shopping.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.shopping.entity.CartDetails;
@Component
public class CartDAO {
	@Autowired
    EntityManager entityManager;
	@Autowired
	EntityTransaction entityTranscation;
	@Autowired
	Scanner sc;

		public void addToCart(CartDetails cartDetails) {
			entityTranscation.begin();
			entityManager.persist(cartDetails);
			entityTranscation.commit();
			System.out.println("Product Added To Cart Successfully...");
		}

		public void viewCartItems(int customerId) {
		    String select = "SELECT cart FROM CartDetails cart WHERE cart.customerid = :cid";
		    Query query = entityManager.createQuery(select);
		    query.setParameter("cid", customerId);
		    List<CartDetails> cartList = query.getResultList();

		    if (cartList.isEmpty()) {
		        System.out.println("Cart is Empty!");
		    } else {
		        int sno = 0;
		        System.out.println("***------Cart Details------***");
		        for (CartDetails cart : cartList) {
		            sno++;
		            System.out.println("S.No: " + sno);
		            System.out.println("Cart ID : " + cart.getCartid());
		            System.out.println("Product ID : " + cart.getProductid());
		            System.out.println("Quantity : " + cart.getQuantity());
		            System.out.println("---------------------------------------------------");
		        }
		    }
		}

	
}
