package Java8_Task_03_Hometask_FunctionInterface;

import java.util.ArrayList;
import java.util.List;

public class CostOfProductsFunction {

	public static double CostCalculation(List<Product> products) {
		double totalcost = 0;
		for (Product product : products) {
			totalcost = totalcost + product.getPrice();
		}
		return totalcost;
	}

	public static void main(String[] args) {
		List<Product> products = new ArrayList<>();
		products.add(new Product("Laptop", 1500.0, "Electronics", "A"));
		products.add(new Product("Smartphone", 800.0, "Electronics", "B"));

		double totalcost = CostCalculation(products);
		System.out.println(totalcost);

	}

}
