package com.shopping.service;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.shopping.dao.CustomerDAO;
import com.shopping.entity.CustomerDetails;
import com.shopping.entity.ProductDetails;

@Component
// to create object
public class CustomerService {
	@Autowired
	Scanner sc;
//	 has-a relation
	@Autowired
	CustomerDAO customerDAO;
	@Autowired
	ProductService productService;
	@Autowired
	CartService cartService;
	@Autowired
	OrderService orderService;
	public void home() {
		System.out.println("Enter \n 1.For Customer Registration \n 2.For Customer Login");
		switch(sc.nextInt()) {
		case 1:
			customerRegistration();
			break;
		case 2:
			customerLogin();
			break;
		default:
			break;
		}
	}
   public void customerRegistration() {
//	   Details of the Customer?through scanner
	   /* previous we did Scanner sc=new Scanner(System.in) multiple time we create then memory size will increase more 
	    * so we use annotation to take values multiple times from bean present in shopping config.*/
	   
	   System.out.println("Enter Customer Name");
	   String name=sc.next();
	   System.out.println("Enter Customer EmailId");
	   String emailId=sc.next();
	   System.out.println("Enter Customer Mobile Number");
	   long mb=sc.nextLong();
	   System.out.println("Enter Customer Address");
	   String address=sc.next();
	   System.out.println("Enter Customer Gender");
	   String gender=sc.next();
	   System.out.println("Enter Customer Password");
	   String password=sc.next();
	   CustomerDetails cuatomerDetails=new CustomerDetails();
	   cuatomerDetails.setName(name);
	   cuatomerDetails.setEmailid(emailId);
	   cuatomerDetails.setMobileno(mb);
	   cuatomerDetails.setAddress(address);
	   cuatomerDetails.setGender(gender);
	   cuatomerDetails.setPassword(password);
//	   it is not store permently in object
	   customerDAO.insertCustomerDetails(cuatomerDetails);//call the method from CustomerDAO
	   
   }
   public void customerOperations(int customerId) {
	   System.out.println("Enter"+ "\n 1.For Product Details"
   +"\n 2.For Cart Details"+ "\n 3.For Order Details ");
	   switch(sc.nextInt()) {
	   case 1:
		   List<ProductDetails> products = productService.selectProductDetails(); // display once
		    System.out.println("Enter S.NO To Select the Product To Purchase Or Add To Cart");
		    int productNo = sc.nextInt();
		    ProductDetails selectedProduct = products.get(productNo - 1); // use list directly
		    

		 // Display selected product
		 System.out.println("Selected Product: " + selectedProduct.getName());
		 System.out.println("Price: " + selectedProduct.getPrice());
		 System.out.println("Brand: " + selectedProduct.getBrand());
		 System.out.println("Category: " + selectedProduct.getCategory());
		 System.out.println("Discount: " + selectedProduct.getDiscount());
		 System.out.println("MFdate: " + selectedProduct.getMfdate());
		 System.out.println("EXdate: " + selectedProduct.getExdate());

		 System.out.println("Enter Quantity");
		 int quantity = sc.nextInt();
		 System.out.println("Enter \n 1.To Buy \n 2.To Add to Cart");
		 int choice = sc.nextInt();

		 if(choice == 1) {
		     orderService.placeOrder(customerId, selectedProduct, quantity);
		 } else {
		     cartService.addProductToCart(customerId, selectedProduct, quantity);
		 }

		   
//	        ProductDetails selectedProduct = productService.getProductBySNo(productNo); // new method in ProductService
//	        System.out.println("Enter Quantity");
//	        int quantity = sc.nextInt();
//	        System.out.println("Enter \n 1.To Buy \n 2.To Add to Cart");
//	        int choice = sc.nextInt();
//	        if(choice == 1) {
//	            orderService.placeOrder(customerId, selectedProduct, quantity);
//	        } else {
//	            cartService.addProductToCart(customerId, selectedProduct, quantity);
//	        }

		   break;
	   case 2:
		   cartService.viewCartItems(customerId);;
		   break;
	   case 3:
		   orderService.viewAllOrders(customerId);
		   break;
	   default:
		 System.out.println("Invalid Choice! Please try again.");  
		   break;
	   }
	   
   }
 
   public void customerLogin() {
	    System.out.println("Enter Customer EmailId");
	    String email = sc.next();
	    System.out.println("Enter Customer Password");
	    String password = sc.next();
	    CustomerDetails customer = customerDAO.findCustomerByEmailAndPassword(email, password);
	    if(customer!=null) {
	    	 int customerId = customer.getCustomerid();
	    	customerOperations(customerId);
	    }
	    else {
	    	System.out.println("Invalid Email or Password. Try again!");
	    }
   }


}
