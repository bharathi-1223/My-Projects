package Java8_Task_05_Hometask_BiFunctionalInterfaces;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public class BifunctionToCalculateCost {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BiFunction<ProductBiFunction, Integer, Double> calculateCost = (product, quantity) -> product.getPrice()
				* quantity;

		ProductBiFunction laptop = new ProductBiFunction("Laptop", 999.99, "Electronics", "A");
		ProductBiFunction phone = new ProductBiFunction("Phone", 499.99, "Electronics", "B");

		Map<ProductBiFunction, Integer> cart = new HashMap<>();
		cart.put(laptop, 2);
		cart.put(phone, 3);

		double totalCost = cart.entrySet().stream()
				.mapToDouble(entry -> calculateCost.apply(entry.getKey(), entry.getValue())).sum();

		System.out.println("Total cost of the cart: $" + totalCost);
	}
}


