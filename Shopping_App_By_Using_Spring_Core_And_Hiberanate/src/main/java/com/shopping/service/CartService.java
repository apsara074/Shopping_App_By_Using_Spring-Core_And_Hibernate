package com.shopping.service;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.shopping.dao.CartDAO;
import com.shopping.entity.CartDetails;
import com.shopping.entity.ProductDetails;

@Component
public class CartService {

    @Autowired
    Scanner sc;
    @Autowired
    CartDAO cartDAO;

    public void addProductToCart(int customerId, ProductDetails product, int quantity) {
        CartDetails cartDetails = new CartDetails();
        cartDetails.setCustomerid(customerId);
        cartDetails.setProductid(product.getId());
        cartDetails.setQuantity(quantity);

        cartDAO.addToCart(cartDetails);
    }

    public void viewCartItems(int customerId) {
        cartDAO.viewCartItems(customerId);
    }

}
