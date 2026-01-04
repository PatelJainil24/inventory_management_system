package com.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Inventory {

	// List to store product objects
	static ArrayList<Product> product_list = new ArrayList<>();

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int choice;

		// Infinite loop for menu
		while (true) {

			// Main Menu
			System.out.println("\n========= INVENTORY MANAGEMENT SYSTEM =========");
			System.out.println("1. Add Stock");
			System.out.println("2. View Stock");
			System.out.println("3. Search Stock");
			System.out.println("4. Edit Stock");
			System.out.println("5. Delete Stock");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");

			choice = sc.nextInt();

			switch (choice) {

			case 1:
				addStock(sc);
				break;

			case 2:
				viewStock();
				break;

			case 3:
				searchStock(sc);
				break;

			case 4:
				editStock(sc);
				break;

			case 5:
				deleteStock(sc);
				break;

			case 6:
				System.out.println("Thank you for using Inventory Management System.");
				System.exit(0);

			default:
				System.out.println("Invalid choice! Please try again.");
			}
		}
	}

	// ---------------- ADD STOCK ----------------
	static void addStock(Scanner sc) {

		System.out.println("\n----- ADD STOCK -----");

		System.out.print("Product ID: ");
		int id = sc.nextInt();

		sc.nextLine(); // consume newline

		System.out.print("Product Name: ");
		String name = sc.nextLine();

		System.out.print("Product Price: ");
		double price = sc.nextDouble();

		System.out.print("Product Quantity: ");
		int quantity = sc.nextInt();

		sc.nextLine();

		System.out.print("Product Company: ");
		String company = sc.nextLine();

		// Create Product object and store in list
		Product p = new Product(id, name, price, quantity, company);
		product_list.add(p);

		System.out.println("Product added successfully!");
	}

	// ---------------- VIEW STOCK ----------------
	static void viewStock() {

		System.out.println("\n----- VIEW STOCK -----");

		if (product_list.isEmpty()) {
			System.out.println("No products available.");
			return;
		}

		for (Product p : product_list) {
			p.displayProduct();
		}
	}

	// ---------------- SEARCH STOCK ----------------
	static void searchStock(Scanner sc) {

		System.out.print("\nEnter Product ID to search: ");
		int id = sc.nextInt();

		boolean found = false;

		for (Product p : product_list) {
			if (p.productId == id) {
				p.displayProduct();
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Product not found!");
		}
	}

	// ---------------- EDIT STOCK ----------------
	static void editStock(Scanner sc) {

		System.out.print("\nEnter Product ID for Edit: ");
		int id = sc.nextInt();

		boolean found = false;

		for (Product p : product_list) {
			if (p.productId == id) {

				sc.nextLine();

				System.out.print("Enter New Product Name: ");
				p.productName = sc.nextLine();

				System.out.print("Enter New Product Price: ");
				p.productPrice = sc.nextDouble();

				System.out.print("Enter New Product Quantity: ");
				p.productQuantity = sc.nextInt();

				sc.nextLine();

				System.out.print("Enter New Product Company: ");
				p.productCompany = sc.nextLine();

				System.out.println("Product updated successfully!");
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Product ID not found!");
		}
	}

	// ---------------- DELETE STOCK ----------------
	static void deleteStock(Scanner sc) {

		System.out.print("\nEnter Product ID for Delete: ");
		int id = sc.nextInt();

		Iterator<Product> it = product_list.iterator();
		boolean found = false;

		while (it.hasNext()) {
			Product p = it.next();
			if (p.productId == id) {
				it.remove();
				System.out.println("Product deleted successfully!");
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Product ID not found!");
		}
	}

}
