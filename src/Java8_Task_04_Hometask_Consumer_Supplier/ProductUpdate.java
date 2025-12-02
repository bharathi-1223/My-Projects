package Java8_Task_04_Hometask_Consumer_Supplier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ProductUpdate {

	public static void updateGradeAndPrint(List<Product> products) {
		Consumer<Product> updateGradeConsumer = product -> {
			if (product.getPrice() > 1000) {
				product.setGrade("Premium");
			}
			System.out.println(product);
		};

		products.forEach(updateGradeConsumer);
	}

	public static void main(String[] args) {
		List<Product> productList = new ArrayList<>();
		productList.add(new Product("Fan", 1999.99, "Electronics", "Standard"));
		productList.add(new Product("Smartphone", 1200.00, "Electronics", "Standard"));
		productList.add(new Product("TV", 1500.00, "Electronics", "Standard"));
		productList.add(new Product("Heater", 150.00, "Electronics", "Standard"));

		updateGradeAndPrint(productList);
	}
}
