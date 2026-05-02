package in.pavan.java.compostion;

import java.util.List;

public class LineItem {
	
	private List<Product> products;
	private String description;
	
	
	public LineItem(List<Product> products, String description) {
		super();
		this.products = products;
		this.description = description;
	}


	public List<Product> getProducts() {
		return products;
	}


	public void setProducts(List<Product> products) {
		this.products = products;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}
	
	
	
	
}
