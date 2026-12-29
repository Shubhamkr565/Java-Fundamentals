package com.products;

import java.util.Comparator;

public class ProductNameComp implements Comparator<Product> {

	@Override
	public int compare(Product product1, Product product2) {
		
		return product1.getProName().compareTo(product2.getProName());
		
		
	}

}
