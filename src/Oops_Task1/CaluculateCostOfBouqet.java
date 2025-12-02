package Oops_Task1;

import java.util.ArrayList;
import java.util.List;
import java.util.ArrayList;

class Flower {
	private String name;
	private double cost;

	public Flower(String name, double cost) {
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

class Bouqet {
	private List<Flower> flowers;

	public Bouqet() {
		flowers = new ArrayList<Flower>();

	}

	public void addFlower(String name) {
		switch (name.toLowerCase()) {
		case "rose":
			flowers.add(new Flower("rose", 10));
			break;

		case "lilly":
			flowers.add(new Flower("lilly", 5));
			break;
		case "jasmine":
			flowers.add(new Flower("jasmine", 4));
			break;
		default:
			System.out.println("flower is not in the list: " + name);

		}

	}

	public double cost() {
		int total = 0;
		for (Flower flower : flowers) {
			total += flower.getCost();
		}
		return total;
	}
}

public class CaluculateCostOfBouqet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bouqet bouqet = new Bouqet();
		bouqet.addFlower("rose");
		bouqet.addFlower("lilly");
		bouqet.addFlower("jasmine");
		bouqet.addFlower("hibiscus");
		double costofbouqet = bouqet.cost();
		System.out.print("Cost of the bouqet is: " + costofbouqet);

	}

}
