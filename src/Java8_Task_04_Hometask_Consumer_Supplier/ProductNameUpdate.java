package Java8_Task_04_Hometask_Consumer_Supplier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ProductNameUpdate {

	public static void updateNameAndPrint(List<Product> products) {
		Consumer<Product> updateNameConsumer = product -> {
			if (product.getPrice() > 3000) {
				product.setName(product.getName() + "*");
			}
			System.out.println(product);
		};

		products.forEach(updateNameConsumer);
	}

	public static void main(String[] args) {
		List<Product> productList = new ArrayList<>();
		productList.add(new Product("fan", 1999.99, "Electronics", "Standard"));
		productList.add(new Product("Smartphone", 3200.00, "Electronics", "Standard"));
		productList.add(new Product("TV", 1500.00, "Electronics", "Standard"));
		productList.add(new Product("Headphones", 150.00, "Electronics", "Standard"));
		productList.add(new Product("heater", 500.00, "Electronics", "Standard"));

		updateNameAndPrint(productList);
	}
}
