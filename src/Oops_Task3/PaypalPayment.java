package Oops_Task3;

public class PaypalPayment extends PaymentMethod {
	private String email;
	private String password;

	public PaypalPayment(String email, String password) {
		super();
		this.email = email;
		this.password = password;
	}

	@Override
	public void processPayment(double amount) {
		if (!validatePaymentDetails()) {
			System.out.println("Invalid Paypal details");
		}
		// Simulate processing payment
		System.out.println("Processing PayPal payment of $" + amount);
	}

	@Override
	public boolean validatePaymentDetails() {
		// Validate email format
		return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
	}

	@Override
	public String getPaymentStatus() {
		return "PayPal payment processed";
	}
}
