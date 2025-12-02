package Java8_Task_03_Hometask_FunctionInterface;

import java.util.ArrayList;
import java.util.List;

public class CostOfElectronicProductsWhosePriceGreaterThan1000 {

	public static double CostOfElectronicProductsWhosePriceGreaterThan1000(List<Product> products) {
		double totalcost = 0;
		for (Product product : products) {
			if (product.getCategory() == "Electronics" && product.getPrice() > 1000)

				totalcost = totalcost + product.getPrice();
		}
		return totalcost;
	}

	public static void main(String[] args) {
		List<Product> products = new ArrayList<>();
		products.add(new Product("Laptop", 1500.0, "Electronics", "A"));
		products.add(new Product("Smartphone", 800.0, "Electronics", "B"));
		products.add(new Product("chair", 400.0, "homeappliances", "B"));
		products.add(new Product("AC", 20000.0, "Electronics", "A"));

		double totalcost = CostOfElectronicProductsWhosePriceGreaterThan1000(products);
		System.out.println(totalcost);
	}
}
