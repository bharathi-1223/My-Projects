package Java8_Task_02_Hometask_Predicates;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ElectronicOrPriceGreaterThan100 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Product> products = new ArrayList<>();
		products.add(new Product("TV", 30000, "Electronics", "A"));
		products.add(new Product("Laptop", 1500.0, "Electronics", "A"));
		products.add(new Product("Smartphone", 800.0, "Electronics", "B"));
		products.add(new Product("Refrigerator", 1200.0, "Home Appliances", "A"));
		products.add(new Product("Book", 50.0, "Books", "C"));
		products.add(new Product("heater", 10.0, "Electronics", "C"));

		Predicate<Product> priceGreaterThan100 = product -> product.getPrice() > 100;
		Predicate<Product> isElectronicCategory = product -> "Electronics".equalsIgnoreCase(product.getCategory());
		Predicate<Product> isPriceGreaterThan100AndElectronicsCategory = priceGreaterThan100.or(isElectronicCategory);
		products.stream().filter(isPriceGreaterThan100AndElectronicsCategory).forEach(System.out::println);

	}

}
