package Java8_Task_08_Hometask_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Transactions {
	private double amount;
	private String currency;
	private String status;

	public double getAmount() {
		return amount;
	}

	public String getCurrency() {
		return currency;
	}

	public String getStatus() {
		return status;
	}

	public Transactions(double amount, String currency, String status) {
		super();
		this.amount = amount;
		this.currency = currency;
		this.status = status;
	}

	@Override
	public String toString() {
		return "Transactions [amount=" + amount + ", currency=" + currency + ", status=" + status + "]";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Transactions> transactions = Arrays.asList(new Transactions(100.0, "INR", "COMPLETED"),
				new Transactions(200.0, "USD", "PENDING"), new Transactions(150.0, "INR", "COMPLETED"),
				new Transactions(300.0, "USD", "COMPLETED"), new Transactions(400.0, "EUR", "FAILED"));

		// Using Streams and Collectors to filter, group, and sum amounts
		Map<String, Double> result = transactions.stream()
				.filter(transaction -> "COMPLETED".equals(transaction.getStatus())).collect(Collectors
						.groupingBy(Transactions::getCurrency, Collectors.summingDouble(Transactions::getAmount)));

		// Printing the result
		result.forEach((currency, totalAmount) -> System.out
				.println("Currency: " + currency + ", Total Amount: " + totalAmount));
	}

}
