package Java8_Task03_Hometask_FunctionInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class CostOfElectronicProductsWhosePriceGreaterThan1000 {
	public static void main(String[] args) {
		List<Product> products = new ArrayList<>();
		products.add(new Product("Laptop", 1500.0, "Electronics", "A"));
		products.add(new Product("Smartphone", 800.0, "Electronics", "B"));
		products.add(new Product("chair", 400.0, "homeappliances", "B"));
		products.add(new Product("AC", 20000.0, "Electronics", "A"));

		Function<List<Product>, Double> costofproducts = cost -> {

			double totalcost = 0;
			for (Product product : cost) {
				if (product.getCategory() == "Electronics" && product.getPrice() > 1000)

					totalcost = totalcost + product.getPrice();
			}
			return totalcost;
		};

		double totalcost = costofproducts.apply(products);
		System.out.println(totalcost);
	}
}
