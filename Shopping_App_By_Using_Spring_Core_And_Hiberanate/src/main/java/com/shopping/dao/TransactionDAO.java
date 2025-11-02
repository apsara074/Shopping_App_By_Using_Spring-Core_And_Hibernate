package com.shopping.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import org.springframework.beans.factory.annotation.Autowired;

public class TransactionDAO {
    
	@Autowired
	EntityManager entityManger;
	@Autowired
	EntityTransaction entityTransaction;
}
