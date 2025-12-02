package Oops_Task3;

public class CreditCardPayment extends PaymentMethod {
	private String cardNumber;
	private String expiryDate;
	private String cvv;

	public CreditCardPayment(String cardNumber, String expiryDate, String cvv) {
		super();
		this.cardNumber = cardNumber;
		this.expiryDate = expiryDate;
		this.cvv = cvv;
	}

	@Override
	public void processPayment(double amount) {

		if (!validatePaymentDetails()) {
			System.out.println("Invalid credit card details");
		}

		System.out.println("Processing credit card payment of $" + amount);

	}

	@Override
	public boolean validatePaymentDetails() {

		return cardNumber.matches("\\d{16}") && expiryDate.matches("(0[1-9]|1[0-2])/\\d{2}");
	}

	@Override
	public String getPaymentStatus() {
		return "Credit card payment processed";
	}
}
