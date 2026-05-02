package in.pavan.java.compostion;

import java.util.ArrayList;
import java.util.List;

public class CompositionDemo {
	
	public static void main(String[] args) {
		
		//create Products
		Product product1 = new Product(1,"Apple",10);
		Product product2 = new Product(2,"Orange",20);
		Product product3 = new Product(3,"bananas",30);
		
		// Creating the list which contains the products
		
		List<Product> products = new ArrayList<Product>();
		
		//adding products to list
		products.add(product1);
		products.add(product2);
		products.add(product3);
		
		// Creating an object of class 2
		LineItem lineItem = new LineItem(products, "These are list of products");
		
		System.out.println(lineItem.getProducts());
		
	}

}
