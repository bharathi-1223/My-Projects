package Java8_Task_04_Hometask_Consumer_Supplier;

import java.io.FileWriter;
import java.io.IOException;
import java.util.function.Consumer;

public class ProductPrint {

	public static void printProduct(Product product, String printParameter) {
		Consumer<Product> productConsumer = p -> {
			if ("file".equalsIgnoreCase(printParameter)) {
				try (FileWriter writer = new FileWriter("product_log.txt", true)) {
					writer.write(p.toString() + System.lineSeparator());
				} catch (IOException e) {
					e.printStackTrace();
				}
			} else {
				System.out.println(p);
			}
		};

		productConsumer.accept(product);
	}

	public static void main(String[] args) {
		Product product = new Product("fan", 600.99, "Electronics", "A");

		printProduct(product, "console");

		printProduct(product, "file");
	}
}
