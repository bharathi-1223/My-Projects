package Java8_Task03_Hometask_FunctionInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class CostOfProductsFunction {

    public static void main(String[] args) {
		List<Product> products = new ArrayList<>();
		products.add(new Product("Laptop", 1500.0, "Electronics", "A"));
		products.add(new Product("Smartphone", 800.0, "Electronics", "B"));

		Function<List<Product>, Double> cost= productcost->{
			double totalcost=0;
			for(Product product:productcost)
			{
				totalcost=totalcost+product.getPrice();
			}
			return totalcost;
		};
		double totalCostOfproducts=cost.apply(products);
		System.out.println("cost of products: " +totalCostOfproducts);

	}

}
