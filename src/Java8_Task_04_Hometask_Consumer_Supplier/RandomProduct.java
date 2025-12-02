package Java8_Task_04_Hometask_Consumer_Supplier;

import java.util.Random;
import java.util.function.Supplier;

public class RandomProduct {

	private static final String[] NAMES = { "Laptop", "Smartphone", "TV", "Headphones", "Gaming PC" };
	private static final String[] CATEGORIES = { "Electronics", "Home Appliances", "Furniture", "Toys", "Books" };
	private static final String[] GRADES = { "Standard", "Premium", "Economy" };
	private static final Random RANDOM = new Random();

	public static Supplier<Product> randomProductSupplier = () -> {
		String name = NAMES[RANDOM.nextInt(NAMES.length)];
		double price = 100 + (5000 - 100) * RANDOM.nextDouble(); // Random price between 100 and 5000
		String category = CATEGORIES[RANDOM.nextInt(CATEGORIES.length)];
		String grade = GRADES[RANDOM.nextInt(GRADES.length)];
		return new Product(name, price, category, grade);
	};

	public static void main(String[] args) {
		
		for (int i = 0; i < 5; i++) {
			Product randomProduct = randomProductSupplier.get();
			System.out.println(randomProduct);
		}
	}
}
