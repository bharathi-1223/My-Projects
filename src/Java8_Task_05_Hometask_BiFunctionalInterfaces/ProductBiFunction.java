package Java8_Task_05_Hometask_BiFunctionalInterfaces;

import java.util.function.BiFunction;

public class ProductBiFunction {

	private String name;
	private double price;
	private String category;
	private String grade;

	public ProductBiFunction(String name, double price, String category, String grade) {
		this.name = name;
		this.price = price;
		this.category = category;
		this.grade = grade;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	@Override
	public String toString() {
		return "Product{" + "name='" + name + '\'' + ", price=" + price + ", category='" + category + '\'' + ", grade='"
				+ grade + '\'' + '}';
	}
	
	 public static void main(String[] args) {
	        
	        BiFunction<String, Double, ProductBiFunction> createProduct = (name, price) -> new ProductBiFunction(name, price, "Default Category", "Default Grade");

	        
	        ProductBiFunction product = createProduct.apply("Laptop", 999.99);

	        System.out.println(product);
	    }
	}

