package com.returntypes;

public class Product {
	
	int productId;
	int color;
	String name;
	int quantity;
	String description;
	String productOwner;
	
	
	
	
	
	
	
	public void setProductId(int id) {
		this.productId = id;
		Product p = new Product();
		p.createProduct(productOwner, description);
		this.createProduct(productOwner, description);
	}
	public int getProductID() {
		return this.productId;
	}
	

	public void createProduct(String productName, String productQuantity) {
		System.out.println("PRODUCT CREATED FOR "+productName+" with QUantity "+productQuantity);
	}
	public Product deleteProduct(int productID) {
		//System.out.println("PRODUCT DELETED for ID "+productID);
		// LOGIC there to delete product and it got dleted and returning the product
		Product p=new Product();
		p.setProductId(productID);
		return p;
	}
	
	

}
