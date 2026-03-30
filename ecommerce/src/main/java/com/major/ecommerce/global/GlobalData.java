package com.major.ecommerce.global;

import java.util.ArrayList;
import java.util.List;

import com.major.ecommerce.Model.Product;

public class GlobalData {

	public static List<Product>cart;
	
	static {
		cart=new ArrayList<Product>();
	}
}