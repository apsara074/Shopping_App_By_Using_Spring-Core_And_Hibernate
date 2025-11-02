package com.shopping.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.shopping.entity.CustomerDetails;
// pre defined we must go java based config, user defined we can go java based or annotation
@Component
public class CustomerDAO {
  
/* It is a Java based configuration
 * To establish connection and create platform we use EntityManager but ORM don't know which data base should establish and perform operation? so ioc container provide bean  which  have  all data  and by using annotation we get Data
	 it is present in entity manager factory */
	
	@Autowired
	EntityManager entityManager;
//	to begin transaction on particular line we use begin() but begin() don't know which data base should transaction so ioc container provide entity transaction
	
	  @Autowired
	 EntityTransaction entityTranscation;
//	  to perform insert automatically by orm we use persist()
	  public void insertCustomerDetails(CustomerDetails customerDetails)
	  {
		  entityTranscation.begin();
//		  to begin transaction before start operation
		  entityManager.persist(customerDetails);
//		  now it give to orm tool it should perform operation
		  entityTranscation.commit();
//		  to store permanently
		  System.out.println(customerDetails.getName()+" Registration Successfull..."); 
	  }
	  public CustomerDetails findCustomerByEmailAndPassword(String email, String password) {
		    try {
		        return entityManager
		                .createQuery(
		                    "SELECT customer FROM CustomerDetails customer WHERE customer.emailid = :email AND customer.password = :password", 
		                    CustomerDetails.class)
		                .setParameter("email", email)
		                .setParameter("password", password)
		                .getSingleResult();
		    } catch (Exception e) {
		        
		        return null; 
		    }
		}



}