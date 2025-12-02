package Java8_Task_04_Hometask_Consumer_Supplier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ProductFilter {

	public static void filterAndUpdatePremiumProducts(List<Product> products) {
		Predicate<Product> isPremium = product -> "Premium".equalsIgnoreCase(product.getGrade());

		Consumer<Product> updateNameConsumer = product -> product.setName(product.getName() + "*");

		products.stream().filter(isPremium).peek(updateNameConsumer).forEach(System.out::println);
	}

	public static void main(String[] args) {
		List<Product> productList = new ArrayList<>();
		productList.add(new Product("Laptop", 999.99, "Electronics", "Standard"));
		productList.add(new Product("Smartphone", 3200.00, "Electronics", "Premium"));
		productList.add(new Product("TV", 1500.00, "Electronics", "Standard"));
		productList.add(new Product("Headphones", 150.00, "Electronics", "Standard"));
		productList.add(new Product("Gaming PC", 3500.00, "Electronics", "Premium"));

		filterAndUpdatePremiumProducts(productList);
	}
}
