package com.SSIProduct;

import java.util.Comparator;

public class ProductPriceComp implements Comparator<Product>{

	@Override
	public int compare(Product Product1, Product Product2) {
		return Double.compare(Product1.getprice(), Product2.getprice());
	}
	

}
