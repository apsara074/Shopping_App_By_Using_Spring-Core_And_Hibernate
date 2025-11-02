package com.shopping.service;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AdminService {

    @Autowired
    ProductService productService;
    @Autowired
    Scanner sc;

    public void addProductByAdmin() {
        System.out.println("***---Admin: Add New Product---***");
        productService.addTheProduct(); 
    }
}
