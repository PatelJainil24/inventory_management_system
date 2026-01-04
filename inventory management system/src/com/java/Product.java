package com.java;

public class Product {
	
	int productId;
    String productName;
    double productPrice;
    int productQuantity;
    String productCompany;

    // Constructor
    public Product(int productId, String productName, double productPrice,
                   int productQuantity, String productCompany) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productQuantity = productQuantity;
        this.productCompany = productCompany;
    }

    // Method to display product details
    public void displayProduct() {
        System.out.println("-----------------------------------");
        System.out.println("Product ID      : " + productId);
        System.out.println("Product Name    : " + productName);
        System.out.println("Product Price   : " + productPrice);
        System.out.println("Product Quantity: " + productQuantity);
        System.out.println("Product Company : " + productCompany);
    }
}
