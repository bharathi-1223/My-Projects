package Oops_Task1;

import java.util.ArrayList;
import java.util.List;

class Pizzabase {

	private String name;
	private double cost;

	public Pizzabase(String name, double cost) {
		this.name = name;
		this.cost = cost;
	}

	public String getName() {
		return name;
	}

	public double getCost() {
		return cost;
	}
}

class Topping {
	private String name;
	private double cost;

	public Topping(String name, double cost) {
		this.name = name;
		this.cost = cost;
	}

	public String getName() {
		return name;
	}

	public double getCost() {
		return cost;
	}
}

class Pizza {
	private Pizzabase pizzabase;
	private List<Topping> toppings;

	public Pizza(Pizzabase pizzabase) {
		this.pizzabase = pizzabase;
		this.toppings = new ArrayList<Topping>();

	}

	public void addToppings(Topping topping) {
		toppings.add(topping);

	}

	public double cost() {
		double totalcost = pizzabase.getCost();
		for (Topping topping : toppings) {
			totalcost += topping.getCost();
		}
		return totalcost;
	}

	public void details() {
		System.out.println("Pizza with: " + pizzabase.getName() + " base");
		System.out.println("Toppings: ");
		for (Topping topping : toppings) {
			System.out.println(topping.getName());
		}
		System.out.println("Total Cost of pizza:" + cost());
	}
}

public class CaluculatePizzaCost {
	public static void main(String[] args) {
		Pizzabase standard = new Pizzabase("Standard", 20);
		Pizzabase soft = new Pizzabase("Soft", 30);

		Topping tomato = new Topping("TOMATO", 2);
		Topping corn = new Topping("CORN", 4);
		Topping mushroom = new Topping("MUSHROOM", 3);

		Pizza pizza = new Pizza(standard);
		pizza.addToppings(corn);
		pizza.addToppings(mushroom);
		pizza.addToppings(tomato);
		pizza.details();

	}
}
