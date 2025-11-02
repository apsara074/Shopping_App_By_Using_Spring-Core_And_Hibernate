package com.shopping.service;

import java.time.LocalDate;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.shopping.dao.OrderDAO;
import com.shopping.entity.OrderDetails;
import com.shopping.entity.ProductDetails;

@Component
public class OrderService {

	@Autowired
	Scanner sc;
	@Autowired
	OrderDAO orderDAO;

	public void placeOrder(int customerId, ProductDetails product, int quantity) {
		System.out.println("Enter Delivery Address:");
		String address = sc.next();

		OrderDetails orderDetails = new OrderDetails();
		orderDetails.setCustomerid(customerId);
		orderDetails.setProductid(product.getId());
		orderDetails.setQuantity(quantity);
		orderDetails.setOrderdate(LocalDate.now());
		orderDetails.setAddress(address);

		orderDAO.insertOrderDetails(orderDetails);
	}

	public void viewAllOrders(int customerId) {
	    orderDAO.selectAllOrders(customerId);
	}

}
