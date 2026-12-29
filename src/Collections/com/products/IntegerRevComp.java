package com.products;

import java.util.Comparator;

public class IntegerRevComp implements Comparator<Integer>{

	@Override
	public int compare(Integer o1, Integer o2) {
		return Integer.compare(o2, o1);
	}

}
