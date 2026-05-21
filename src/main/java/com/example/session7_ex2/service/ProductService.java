package com.example.session7_ex2.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(String productName) {
        System.out.println("Da them san pham: " + productName);
    }
}
