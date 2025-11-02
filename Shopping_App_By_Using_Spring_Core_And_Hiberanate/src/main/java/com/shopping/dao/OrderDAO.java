package com.shopping.dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.shopping.entity.OrderDetails;

@Component
public class OrderDAO {

	@Autowired
	EntityManager entityManager;
	@Autowired
	EntityTransaction entityTransaction;
	@Autowired
	Scanner sc;

	public void insertOrderDetails(OrderDetails orderDetails) {
		entityTransaction.begin();
		entityManager.persist(orderDetails);
		entityTransaction.commit();
		System.out.println("Order Placed Successfully...");
	}

	public void selectAllOrders(int customerId) {
	    String select = "select orderD from OrderDetails orderD where orderD.customerid = :cid";
	    Query query = entityManager.createQuery(select);
	    query.setParameter("cid", customerId);
	    List<OrderDetails> orderList = query.getResultList();

	    if (orderList.isEmpty()) {
	        System.out.println("No Orders Found!");
	    } else {
	        int sno = 0;
	        System.out.println("***------Order Details------***");
	        for (OrderDetails order : orderList) {
	            sno++;
	            System.out.println("S.No: " + sno);
	            System.out.println("Order ID : " + order.getOrderid());
	            System.out.println("Product ID : " + order.getProductid());
	            System.out.println("Quantity : " + order.getQuantity());
	            System.out.println("Order Date : " + order.getOrderdate());
	            System.out.println("Delivery Address : " + order.getAddress());
	            System.out.println("---------------------------------------------------");
	        }
	    }
	}

	
}
