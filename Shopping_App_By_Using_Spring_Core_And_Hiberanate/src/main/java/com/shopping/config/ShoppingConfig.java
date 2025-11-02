package com.shopping.config;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages ="com.shopping")

//instead of creating so many classes in app.java we use this component scan will scan all classes .
// to provide multiple packages {",,"} but we use common package which all information

public class ShoppingConfig {
	@Bean
  public Scanner scannerClassBean() {
	  return new Scanner(System.in);
  }
	@Bean
  public EntityManagerFactory entityManagerFactoryBean() {
	 return Persistence.createEntityManagerFactory("Shopping_App_By_Using_Spring_Core_And_Hiberanate");
//	 to load persistence.xml file
	 }
	
	@Bean
	public EntityManager entityManagerBean(EntityManagerFactory factory) {
		return factory.createEntityManager();
//		to create platform to do crud operations
	}
	
	@Bean
	public EntityTransaction entityTransactionBean(EntityManager entityManager) {
		return entityManager.getTransaction();
//		To Convert jpql query to sql 
	}
	
}
