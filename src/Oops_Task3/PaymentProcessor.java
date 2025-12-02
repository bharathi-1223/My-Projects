package Oops_Task3;

import java.util.ArrayList;
import java.util.List;

public class PaymentProcessor {
	private List<String> transactionHistory = new ArrayList<>();

	public void process(PaymentMethod paymentMethod, double amount) {
		try {
			paymentMethod.processPayment(amount);
			transactionHistory.add("Payment method: " + paymentMethod.getClass().getSimpleName() + ", Amount: $"
					+ amount + ", Status: Success");
		} catch (Exception e) {
			transactionHistory.add("Payment method: " + paymentMethod.getClass().getSimpleName() + ", Amount: $"
					+ amount + ", Status: Failed, Reason: " + e.getLocalizedMessage());

		}
	}

	public List<String> getTransactionHistory() {
		return transactionHistory;
	}

}
