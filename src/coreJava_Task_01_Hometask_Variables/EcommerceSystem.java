package coreJava_Task_01_Hometask_Variables;

import java.util.ArrayList;
import java.util.List;

class Product {
	String productId;
	double price;
	int quantityOnHand;
	String name;

	public Product(String productId, double price, int quantityOnHand, String name) {
		this.productId = productId;
		this.price = price;
		this.quantityOnHand = quantityOnHand;
		this.name = name;
	}

	public double totalcost() {
		return price * quantityOnHand;
	}

	public String productname() {
		return name;
	}
}

class ShoppingCart {

	List<Product> cart = new ArrayList<>();

	public void addProduct(Product product) {
		cart.add(product);
		System.out.println("Item in the cart:" + product);
	}

	public void removeProduct(Product product) {
		cart.remove(product);
	}

	public double calculateTotal() {
		double totalbill = 0;
		for (Product product : cart) {
			totalbill = totalbill + product.totalcost();
		}
		return totalbill;

	}

	public void cartItems() {
		for (Product product : cart) {
			System.out.println("Items in the cart : " + product.productname() + " price is:" + product.price);
		}
	}
}

public class EcommerceSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Product product1 = new Product("PROD1", 1000, 2, "BOOK");
		Product product2 = new Product("PROD2", 10000, 1, "CAMERA");
		Product product3 = new Product("PROD3", 7500, 1, "CYCLE");
		Product product4 = new Product("PROD1", 800, 2, "BAG");

		ShoppingCart cart = new ShoppingCart();
		cart.addProduct(product1);
		cart.addProduct(product2);
		cart.addProduct(product3);
		cart.addProduct(product4);
		cart.cartItems();

		System.out.println("Total price of cart: " + cart.calculateTotal());

		cart.removeProduct(product1);
		cart.cartItems();

		System.out.print("Items in cart:" + cart.calculateTotal());

	}

}
