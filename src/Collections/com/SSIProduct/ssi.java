package com.SSIProduct;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ssi {

	public static void main(String[] args) {

		List<Product> list = new ArrayList<>();

		Scanner sc = new Scanner(System.in);

		System.out.println("Add Product....");

		while (true) {
			System.out.println("Enter Product ID: ");
			int id = sc.nextInt();

			System.out.println("Enter Product Name: ");
			String name = sc.next();

			System.out.println("Ente Product Price: ");
			double price = sc.nextDouble();

			Product products = new Product(id, name, price);
			list.add(products);

			System.out.println("Add More Product: (Y/N)");
			String choice = sc.next();

			if (choice.equalsIgnoreCase("y")) {
				continue;
			} else {
				break;
			}
		}

		for (Product product : list) {
			System.out.println(product);
		}

		while (true) {
			System.out.println("Sort all products: \n 1. Name wise: \n 2. Price Wise \n 3. Exit");
			int choice = sc.nextInt();

			if (choice == 1) {
				Collections.sort(list, new ProductNameComp());
				for (Product product : list) {
					System.out.println(product);
				}
			} else if (choice == 2) {
				Collections.sort(list, new ProductPriceComp());
				for (Product product : list) {
					System.out.println(product);
				}
			} else if (choice == 3) {
				System.out.println("Thank You");
				break;
			} else {
				System.out.println("Invalid Input. Choice 1,2 or 3.");
			}
			
		}
		sc.close();
	}

}
