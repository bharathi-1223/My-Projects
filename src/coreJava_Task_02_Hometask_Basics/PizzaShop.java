package coreJava_Task_02_Hometask_Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Pizza {
	int size;
	String base;
	List<String> toppings;

	public Pizza(int size, String base, List<String> toppings) {
		super();
		this.size = size;
		this.base = base;
		this.toppings = toppings;
	}

	public void pizzadetails() {
		System.out.println("Pizza base:" + base + " size: " + size + " Toppings :" + toppings);
	}

}

class pannerPizza extends Pizza {
	public pannerPizza(String base, int size, List<String> toppings) {
		super(size, base, toppings);
	}
}

class nonVegPizza extends Pizza {

	public nonVegPizza(int size, String base, List<String> toppings) {
		super(size, base, toppings);
	}

}

public class PizzaShop {

	public static void main(String[] args) {
		List<String> toppings = Arrays.asList("panner", "corn", "tomato");
		Pizza pizza = new pannerPizza("soft", 10, toppings);
		pizza.pizzadetails();

		List<String> toppings1 = Arrays.asList("cheese", "chicken", "onion");
		Pizza pizza1 = new nonVegPizza(16, "soft", toppings1);
		pizza1.pizzadetails();

	}

}
