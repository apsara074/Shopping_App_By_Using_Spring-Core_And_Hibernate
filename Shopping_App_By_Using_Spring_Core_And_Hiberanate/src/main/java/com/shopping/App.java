package com.shopping;

import java.util.Scanner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.shopping.config.ShoppingConfig;
import com.shopping.service.AdminService;
import com.shopping.service.CustomerService;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ShoppingConfig.class);

        CustomerService customerService = context.getBean(CustomerService.class);
        AdminService adminService = context.getBean(AdminService.class);
        Scanner sc = context.getBean(Scanner.class);

        System.out.println("Enter your role:");
        System.out.println("1. Admin");
        System.out.println("2. Customer");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                // Admin adds product
                adminService.addProductByAdmin();
                break;

            case 2:
                customerService.home();
                break;

            default:
                System.out.println("Invalid Role Choice");
        }
    }
}
